package game;
import java.util.ArrayList;
import java.util.Objects;

import game.tile.Direction;

public class Position {
    
    private int x;
    private int y;


    public Position(int x,int y){
        this.x = x;
        this.y = y;
    }



    public int getX(){
        return this.x;
    }

    public int getY(){
        return this.y;
    }

    public Position providePositionAtRelativeGivenDirection(Direction d){

        switch (d) {
            case NORTH : return new Position(this.x, this.y+1);
            case EAST : return new Position(this.x+1, this.y);
            case SOUTH : return new Position(this.x, this.y-1);
            case WEST : return new Position(this.x-1, this.y);
            default : return null;
        }

    }


    public ArrayList<Position> provideAdjacentPositions(){
      ArrayList<Position> res = new ArrayList<>();

      res.add(new Position(this.getX()+1,this.getY()));
      res.add(new Position(this.getX()-1,this.getY()));
      res.add(new Position(this.getX(),this.getY()+1));
      res.add(new Position(this.getX(),this.getY()-1));
      
      return res;

   }


   public ArrayList<Position> provideAdjacentAndDiagonalPositions(){
        ArrayList<Position> res = this.provideAdjacentPositions();

       res.add(new Position(this.x+1,this.y+1));
       res.add(new Position(this.x-1,this.y-1));
       res.add(new Position(this.x+1,this.y-1));
       res.add(new Position(this.x-1,this.y+1));
       return res;
    }

    public boolean equals(Object o){
        if(! (o instanceof Position))return false;
        Position p = (Position) o;
        return p.x == this.x && this.y == p.y;
    }


    public int hashCode(){
        return Objects.hash(x,y);
    }


}
