package tests.game;
import java.util.ArrayList;
import java.util.EnumMap;
import java.util.Map;

import game.tile.*;
import game.*;

public class MainTest {

    public static void main(String[] args) {

        // 1. joueurs
        ArrayList<Player> players = new ArrayList<>();
        players.add(new Player("Alice"));
        players.add(new Player("Bob"));

        // 2. game
        Game game = new Game(players);
        Board board = game.getBoard();

        // 3. position
        Position p = new Position(0, 1);

        // 4. cityGroups obligatoire
        Map<Direction, Integer> cityGroups = new EnumMap<>(Direction.class);
        Map<Direction, Integer> fieldGroups = new EnumMap<>(Direction.class);
        Map<Direction, Integer> roadGroups = new EnumMap<>(Direction.class);

        cityGroups.put(Direction.NORTH, 0);
        cityGroups.put(Direction.EAST, 0);
        cityGroups.put(Direction.SOUTH, 0);
        cityGroups.put(Direction.WEST, 0);

        fieldGroups.put(Direction.NORTH, -1);
        fieldGroups.put(Direction.EAST, -1);
        fieldGroups.put(Direction.SOUTH, -1);
        fieldGroups.put(Direction.WEST, -1);

        roadGroups.put(Direction.NORTH, -1);
        roadGroups.put(Direction.EAST, -1);
        roadGroups.put(Direction.SOUTH, -1);
        roadGroups.put(Direction.WEST, -1);

        // 5. créer tile
        Tile tile = new Tile(
                TerrainType.CITY,
                TerrainType.CITY,
                TerrainType.FIELD,
                TerrainType.FIELD,
                CentreFeature.NONE,
                cityGroups,
                fieldGroups,
                roadGroups
        );

        // 6. placer tile
        try {
            board.addTileAtPosition(p.getX(), p.getY(), tile);
        }
        catch(CantPlaceTileHereException e){
            System.out.println("blem");
        }

        System.out.println("Tile placée : " + tile);

        // 7. tester road
        boolean validRoad = game.checkValidRoadTilePlacementAtGivenPosition(p, tile);

        System.out.println("Road valid: " + validRoad);


        // 8. tester abbey
        boolean abbey = game.shouldAbbeyAtPositionGivePointsDuringGame(p);

        System.out.println("Abbey points: " + abbey);


        // 9. tester city explorer

        ArrayList<Position> explored = new ArrayList<>();

        boolean cityClosed = game.positionsGiveCityPointsExplorer(
                p,
                0,
                explored
        );

        System.out.println("City closed: " + cityClosed);



        game.getBoard().showBoard();

        Tile tileCheckRoad = new Tile(
                TerrainType.CITY,
                TerrainType.ROAD,
                TerrainType.FIELD,
                TerrainType.ROAD,
                CentreFeature.NONE,
                cityGroups,
                fieldGroups,
                roadGroups
        );


        boolean checkroute = game.checkValidRoadTilePlacementAtGivenPosition(new Position(1, 0), tileCheckRoad);


        System.out.println("check route : " + checkroute);

        // ===============================
        // TEST VILLE NON FERMÉE
        // ===============================

        Position cityPos1 = new Position(1, 1);

        Tile cityTile1 = new Tile(
                TerrainType.CITY,
                TerrainType.FIELD,
                TerrainType.FIELD,
                TerrainType.FIELD,
                CentreFeature.NONE,
                cityGroups,
                fieldGroups,
                roadGroups
        );

        try {
            board.addTileAtPosition(cityPos1.getX(), cityPos1.getY(), cityTile1);
        } catch (CantPlaceTileHereException e) {
            System.out.println("Erreur placement cityTile1");
        }

        boolean cityOpen = game.shouldPositionGiveCityPoints(cityPos1);

        System.out.println("City closed (should be false): " + cityOpen);


        // ===============================
        // TEST VILLE FERMÉE
        // ===============================

        // tuile qui ferme la ville

        Position cityPos2 = new Position(1, 2);

        Tile cityTile2 = new Tile(
                TerrainType.FIELD,
                TerrainType.FIELD,
                TerrainType.CITY,
                TerrainType.FIELD,
                CentreFeature.NONE,
                cityGroups,
                fieldGroups,
                roadGroups
        );

        try {
            board.addTileAtPosition(cityPos2.getX(), cityPos2.getY(), cityTile2);
        } catch (CantPlaceTileHereException e) {
            System.out.println("Erreur placement cityTile2");
        }

        boolean cityClosedTest = game.shouldPositionGiveCityPoints(cityPos1);

        System.out.println("City closed (should be true): " + cityClosedTest);


        // ===============================
        // AFFICHAGE FINAL
        // ===============================

        System.out.println("\nPlateau final :");

        board.showBoard();

    }
}