package game;
import game.tile.Tile;

public class Player {
    private String name;
    private int score;

    public Player(String name) {
        this.name = name;
        this.score = 0;
    }

    public String getName(){
        return this.name;
    }

    public int getScore(){
        return this.score;
    }

    public void addPoints(int points) {
        this.score += points;
    }

    public void placeTile(Board board, int x, int y, Tile tile) throws CantPlaceTileHereException {
        board.addTileAtPosition(x, y, tile);
        System.out.println(name + "placed a tile at (" + x + "," + y + ")");

    } 

    @Override
    public String toString(){
        return "Player{name='" + name + "', score=" + score + "}";       
    }
}

