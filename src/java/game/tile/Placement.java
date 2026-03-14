package game.tile;

import game.Position;

public class Placement {
    private Tile tile;
    private Position position;
    private Direction meeple;



    public Placement(Tile tile, Position position ,Direction d ){
        this.tile = tile;
        this.position = position;
        this.meeple = d;
    }


    public Tile getTile(){
        return this.tile;
    }

    public Position getPosition(){
        return this.position;
    }

    public Direction getMeepleDirection(){
        return this.meeple;
    }



}





