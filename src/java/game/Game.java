package game;

import java.net.URI;
import java.net.URISyntaxException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import game.tile.*;

public class Game {

    private Board board;
    private ArrayList<Player> players;
    private ArrayList<Position> scoredCities;
    private Player currentPlayer;
    private TileDeck deck;
    private WebSocketRefree wsr;
    private GameRefree refree;

    // constructeur pour les tests
    public Game(List<Player> players2) {

        if (players2 == null || players2.size() < 2 || players2.size() > 5) {
            throw new IllegalArgumentException("le nombre de joueurs doit être entre 2 et 5");
        }

        this.board = new Board();
        this.players = new ArrayList<>(players2);
        this.scoredCities = new ArrayList<>();
        this.currentPlayer = this.players.get(0);
        this.deck = new TileDeck();

        this.refree = null;
    }

    // constructeur pour le jeu réel
    public Game(URI serverUri) throws URISyntaxException {

        

        this.board = new Board();
        
        this.scoredCities = new ArrayList<>();
        
        this.deck = new TileDeck();

        this.refree = new GameRefree(serverUri);

        this.players = this.refree.waitAndGiveListOfPlayers(25000);
        this.currentPlayer = this.players.get(0);
    }

    public Board getBoard() {
        return this.board;
    }

    public ArrayList<Player> getPlayerList() {
        return this.players;
    }

    public void nextTurn() {
        int next = (this.players.indexOf(this.currentPlayer) + 1) % this.players.size();
        this.currentPlayer = this.players.get(next);
    }

    public void playGame() {

        if (this.refree == null) {
            throw new IllegalStateException("GameRefree non initialisé (mode test)");
        }
        this.refree.clearMessages();

        while (!deck.isDeckEmpty()) {

            Tile t = this.deck.popTile();

            this.refree.OfferTileToCurrentPlayer(t);
            boolean placementIsCorrect = false;
            Placement p = this.refree.getLastPlaceTileMessageFromCurrentPlayerWhileAllowingToRotateTile();
            int pointsToGive = 0;
            while (p == null || !placementIsCorrect) {
                System.out.println("le joueur a entré un mauvais placement ou n'a pas envoyé de message");
                p = this.refree.getLastPlaceTileMessageFromCurrentPlayerWhileAllowingToRotateTile();

                placementIsCorrect = this.checkValidPlacementAtGivenPositionForAnyTile(p.getPosition(), t);

            }
            try {
                this.board.addTileAtPosition(p.getPosition().getX(), p.getPosition().getY(), t);
            } catch (CantPlaceTileHereException e) {
                System.out.println("big trouble here");
            }

            this.refree.acceptTurn(null);

            HashMap<Player, Integer> points = this.calculatePointsForEveryOne();

            for (Player player : this.players) {

                if (points.get(player) != null && points.get(player) > 0) {
                    this.refree.sendGivePointsToPlayer(player, points.get(player));
                }

            }

            this.nextTurn();

        }
    }

    public HashMap<Player, Integer> calculatePointsForEveryOne() {
        return new HashMap<>();
    }

    public boolean checkValidPlacementAtGivenPositionForAnyTile(Position position, Tile tile) {
        boolean bHasOneAdjacent = false;
        for (Direction d : Direction.values()) {
            Tile adjacentTile = this.board.provideAdjacentTileAtGivenDirection(position, d);
            if (adjacentTile != null) {
                bHasOneAdjacent = true;

                if (adjacentTile.getSide(d.opposite()) != tile.getSide(d)) {
                    return false;
                }
            }
        }
        return bHasOneAdjacent;
    }

    public boolean checkValidRoadTilePlacementAtGivenPosition(Position position, Tile tile) {
        boolean tileContainsRoad = false;
        boolean bHasAtLeastOneSideConnectedToRoad = false;
        for (Direction d : Direction.values()) {
            if (tile.getSide(d) == TerrainType.ROAD) {
                tileContainsRoad = true;
            }
        }

        if (!tileContainsRoad)
            return false;
        for (Direction d : Direction.values()) {
            Tile t = this.board.provideAdjacentTileAtGivenDirection(position, d);
            if (t != null) {
                TerrainType givenTileSide = tile.getSide(d);
                TerrainType adjacentTileSide = t.getSide(d);
                if (givenTileSide == TerrainType.ROAD) {
                    if (adjacentTileSide != TerrainType.ROAD) {
                        return false;
                    }
                    bHasAtLeastOneSideConnectedToRoad = true;
                }
                if (givenTileSide != TerrainType.ROAD && adjacentTileSide == TerrainType.ROAD) {
                    return false;
                }
            }

        }
        return bHasAtLeastOneSideConnectedToRoad;
    }

    public boolean shouldAbbeyAtPositionGivePointsDuringGame(Position p) {
        Tile t = this.board.provideTileAtPosition(p);
        ArrayList<Tile> adjacentAndDiagonal = this.board.provideAdjacentAndDiagonalTilesToGivenPosition(p);
        if (t != null) {
            if (t.getCentreFeature() == CentreFeature.ABBEY) {
                return adjacentAndDiagonal.size() == 8;
            }

        }

        return false;
    }

    public boolean shouldPositionGiveCityPoints(Position p) {
        Tile t = this.board.provideTileAtPosition(p);
        if (t == null) {
            return false;
        }
        if (t.provideNumberOfCitySides() == 0) {
            return false;
        }

        ArrayList<Direction> cityDirections = t.provideDirectionsOfCity();
        for (Direction d : cityDirections) {
            Integer group = t.getCityGroups().get(d);
            ArrayList<Position> explored = new ArrayList<>();
            boolean closed = this.positionsGiveCityPointsExplorer(p, group, explored);
            if (closed) {
                return true;
            }
        }
        return false;
    }

    public boolean positionsGiveCityPointsExplorer(Position p, Integer group,
            ArrayList<Position> alreadyExploredPositions) {
        Tile t = this.board.provideTileAtPosition(p);
        if (alreadyExploredPositions.contains(p)) {
            return true;
        }
        alreadyExploredPositions.add(p);
        if (t != null) {
            if (t.provideNumberOfCitySides() > 0) {
                ArrayList<Direction> citySides = t.provideDirectionsOfCity();
                for (Direction d : citySides) {
                    Integer tileGroup = t.getCityGroups().get(d);
                    if (  tileGroup == null || !tileGroup.equals(group)) {
                        continue;
                    }
                    Tile adjacentTileAtDirection = this.board.provideAdjacentTileAtGivenDirection(p, d);
                    if (adjacentTileAtDirection == null)
                        return false;
                    if (adjacentTileAtDirection.getSide(d.opposite()) != TerrainType.CITY) {
                        return false;
                    }
                    if (!alreadyExploredPositions.contains(p.providePositionAtRelativeGivenDirection(d))) {
                        boolean closed = this.positionsGiveCityPointsExplorer(
                                p.providePositionAtRelativeGivenDirection(d),
                                adjacentTileAtDirection.getCityGroups().get(d.opposite()),
                                alreadyExploredPositions);
                        if (!closed)
                            return false;
                    }

                }
            }
        }

        return true;
    }

    public int getCityPointsOfPosition(Position p) {
        Tile t = this.board.provideTileAtPosition(p);
        int total = 0;
        if (t == null) {
            return total;
        }
        if (t.provideNumberOfCitySides() == 0) {
            return total;
        }

        ArrayList<Direction> cityDirections = t.provideDirectionsOfCity();
        for (Direction d : cityDirections) {
            Integer group = t.getCityGroups().get(d);
            ArrayList<Position> explored = new ArrayList<>();
            boolean closed = this.positionsGiveCityPointsExplorer(p, group, explored);
            if (closed) {
                if (this.scoredCities.containsAll(explored)) {
                    continue;
                } else {
                    scoredCities.addAll(explored);
                    total += explored.size() * 2;
                }
            }

        }
        return total;
    }

    public boolean shouldPositionGiveRoadPoints(Position p) {
        Tile t = this.board.provideTileAtPosition(p);
        if (t == null) {
            return false;
        }
        if (t.getNumberOfRoadSides() == 0) {
            return false;
        }

        ArrayList<Direction> roadDirections = t.provideDirectionsOfRoad();

        for (Direction d : roadDirections) {
            Integer group = t.getRoadGroups().get(d);
            ArrayList<Position> explored = new ArrayList<>();
            boolean closed = this.positionsGiveRoadPointsExplorer(p, group, explored);
            if (closed) {
                return true;
            }
        }
        return false;
    }

    public boolean positionsGiveRoadPointsExplorer(Position p, Integer group,
            ArrayList<Position> alreadyExploredPositions) {
        Tile t = this.board.provideTileAtPosition(p);
        if (alreadyExploredPositions.contains(p)) {
            return true;
        }
        alreadyExploredPositions.add(p);
        if (t != null) {
            if (t.getNumberOfRoadSides() > 0) {
                ArrayList<Direction> roadSides = t.provideDirectionsOfRoad();
                for (Direction d : roadSides) {
                    Integer tileGroup = t.getRoadGroups().get(d);
                    if (tileGroup == null || !tileGroup.equals(group)) {
                        continue;
                    }
                    Tile adjacentTile = this.board.provideAdjacentTileAtGivenDirection(p, d);
                    if (adjacentTile == null) {
                        return false;
                    }
                    if (adjacentTile.getSide(d.opposite()) != TerrainType.ROAD) {
                        return false;
                    }
                    Position nextPosition = p.providePositionAtRelativeGivenDirection(d);
                    if (!alreadyExploredPositions.contains(nextPosition)) {
                        Integer nextGroup = adjacentTile.getRoadGroups().get(d.opposite());
                        if (nextGroup == null) {
                            return false;
                        }

                        boolean closed = this.positionsGiveRoadPointsExplorer(nextPosition, nextGroup,
                                alreadyExploredPositions);
                        if (!closed) {
                            return false;
                        }
                    }
                }

            }
        }
        return true;
    }

    public int getRoadPointsOfPosition(Position p) {
        Tile t = this.board.provideTileAtPosition(p);
        int total = 0;
        if (t == null) {
            return total;
        }
        if (t.getNumberOfRoadSides() == 0) {
            return total;
        }
        ArrayList<Direction> roaDirections = t.provideDirectionsOfRoad();
        for (Direction d : roaDirections) {
            Integer group = t.getRoadGroups().get(d);
            ArrayList<Position> explored = new ArrayList<>();
            boolean closed = this.positionsGiveRoadPointsExplorer(p, group, explored);
            if (closed) {
                total += explored.size();
            }
        }
        return total;
    }
}
