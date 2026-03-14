
package game;
import java.util.Map;

import game.tile.CentreFeature;
import game.tile.TerrainType;
import game.tile.Tile;

import game.tile.Direction;

import java.lang.reflect.Array;
import java.net.PortUnreachableException;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Set;


public class Board {

   private Map<Position, Tile> tiles;

   public Board() {
   this.tiles = new HashMap<>();

   Map<Direction,Integer> cityGroups = new HashMap<>();
   Map<Direction,Integer> fieldGroups = new HashMap<>();
   Map<Direction,Integer> roadGroups = new HashMap<>();

   cityGroups.put(Direction.NORTH, 0);
   cityGroups.put(Direction.EAST, -1);
   cityGroups.put(Direction.WEST, -1);
   cityGroups.put(Direction.SOUTH, -1);

   fieldGroups.put(Direction.NORTH, -1);
   fieldGroups.put(Direction.EAST, -1);
   fieldGroups.put(Direction.WEST, 0);
   fieldGroups.put(Direction.SOUTH, 0);

   roadGroups.put(Direction.NORTH, -1);
   roadGroups.put(Direction.EAST, 0);
   roadGroups.put(Direction.WEST, 0);
   roadGroups.put(Direction.SOUTH, -1);

   this.tiles.put(
      new Position(0, 0),
      new Tile(
         TerrainType.CITY,
         TerrainType.ROAD,
         TerrainType.FIELD,
         TerrainType.ROAD,
         CentreFeature.NONE,
         cityGroups,
         fieldGroups,
         roadGroups
      )
   );
}



   public Set<Position> getPositions(){
      return this.tiles.keySet();
      
   }

   public Collection<Tile> getTiles(){
      return this.tiles.values();
   }




   public Tile provideTileAtPosition(Position p ){
      return this.tiles.get(p);
   }

   public void addTileAtPosition(int x,int y,Tile tile) throws CantPlaceTileHereException {
      
      Position position = new Position(x, y);
      
      boolean adjacentTileExists = false;

      ArrayList<Position> adjacents = new ArrayList<>();
      adjacents.add(new Position(x+1, y));
      adjacents.add(new Position(x-1, y));
      adjacents.add(new Position(x, y+1));
      adjacents.add(new Position(x, y-1));

      for (Position p : adjacents){
         if (this.tiles.keySet().contains(p)){
            adjacentTileExists = true;
            break;
         }

      }
      if (adjacentTileExists){
         this.tiles.put(position, tile);
      }
      else{
         throw new CantPlaceTileHereException("can't place a tile that is not connected to others");
      }

   }


   public Tile provideAdjacentTileAtGivenDirection(Position givenPos ,Direction d){

      Position pos = givenPos.providePositionAtRelativeGivenDirection(d);

      return this.tiles.get(pos);

   }




   public ArrayList<Tile> provideAdjacentTilesToGivenPosition(Position position){
      ArrayList<Tile> adjacentsToGivenTile = new ArrayList<>();
      
      ArrayList<Position> adjacentPositions  = position.provideAdjacentPositions();
      
      for (Position p : adjacentPositions){
         if (this.tiles.containsKey(p)){
            
            adjacentsToGivenTile.add(this.tiles.get(p));

         }
      }

      return adjacentsToGivenTile;

   }

   public ArrayList<Tile> provideAdjacentAndDiagonalTilesToGivenPosition(Position p ){
      ArrayList<Tile> adjacentAndDiagonalToGivenTile = new ArrayList<>();

      for (Position pos : p.provideAdjacentAndDiagonalPositions()){
         if (this.tiles.containsKey(pos)){
            adjacentAndDiagonalToGivenTile.add(this.tiles.get(pos));
         }
      }

      return adjacentAndDiagonalToGivenTile;
   }




   public void showBoard(){
      
      HashMap<Position,Tile> positionsFilledWithNull = new HashMap<>();

      int minX = 0;
      int minY = 0;

      int maxX = 0;
      int maxY = 0;


      for (Position p : tiles.keySet()){

         if (p.getX() < minX){
            minX = p.getX();
         }

         if (p.getY() < minY){
            minY = p.getY();
         }

         if (p.getX() > maxX){
            maxX = p.getX();
         }

         if (p.getY() > maxY){
            maxY = p.getY();
         }
      }

      for (int y = maxY ; y >= minY; y--){
         for (int x = minX ; x <= maxX ; x++){
            Position p = new Position(x, y);
            String debut = "[ " + p.getX() + " " + p.getY() + " ";

            if (tiles.keySet().contains(p)){
               debut = debut + this.tiles.get(p).toString();  
            }
            else {
               debut = debut + " VIDE ";
            }
            System.out.print(debut + " ] " );
         }

         System.out.println();
      
      }

   }

}