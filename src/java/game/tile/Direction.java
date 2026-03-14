package game.tile;

/* Enumeration Direction pour représenter les 4 directions d'une tuile  */

public enum Direction {
    NORTH,
    EAST,
    SOUTH,
    WEST;


    public Direction opposite(){
        switch (this){
            case NORTH : return SOUTH;
            case SOUTH : return NORTH;
            case EAST : return WEST;
            case WEST : return EAST;
            default : return null;
        }
    }
}