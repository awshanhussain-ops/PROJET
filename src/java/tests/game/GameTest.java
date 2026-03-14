package tests.game;
import static org.junit.jupiter.api.Assertions.*;

import java.util.*;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.BeforeEach;

import game.*;
public class GameTest {

    private Game game;

     @BeforeEach
    public void before() {
        List<Player> players = new ArrayList<>();
        players.add(new Player("p1"));
        players.add(new Player("p2"));
        this.game = new Game(players);
    }


    @Test
    public void simpleCityGivePointTest() throws  Exception{

        this.game.getBoard().addTileAtPosition(0,1,TileSetForTesting.CITY_SOUTH_ONLY);

        assertTrue(this.game.shouldPositionGiveCityPoints(new Position(0,1)));

        assertTrue(this.game.getCityPointsOfPosition(new Position(0, 1)) == 4);
    }

    @Test
    public void compleCityGivePointTest() throws Exception{

        this.game.getBoard().addTileAtPosition(0, 1, TileSetForTesting.CITY_NORTH_AND_SOUTH_CONNECTED);

        assertFalse(this.game.shouldPositionGiveCityPoints(new Position(0, 0)));


        this.game.getBoard().addTileAtPosition(0, 2, TileSetForTesting.CITY_SOUTH_ONLY);
        assertTrue(this.game.shouldPositionGiveCityPoints(new Position(0, 0)));
        assertTrue(this.game.getCityPointsOfPosition(new Position(0, 0)) == 6);
        assertTrue(this.game.getCityPointsOfPosition(new Position(0, 0)) == 0);

    }


    @Test
    public void UShapeCityGivePointTest() throws Exception{

        this.game.getBoard().addTileAtPosition(0, 1, TileSetForTesting.CITY_NORTH_ONLY);


        this.game.getBoard().addTileAtPosition(0, 2, TileSetForTesting.CITY_NORTH_AND_EAST_CONNECTED);

        
        assertFalse(this.game.shouldPositionGiveCityPoints(new Position(0,2)));
        this.game.getBoard().addTileAtPosition(0, 3, TileSetForTesting.CITY_EAST_AND_SOUTH_CONNECTED);

        
        assertFalse(this.game.shouldPositionGiveCityPoints(new Position(0,2)));
        assertFalse(this.game.shouldPositionGiveCityPoints(new Position(0,3)));
        
        this.game.getBoard().addTileAtPosition(1, 3, TileSetForTesting.CITY_EAST_AND_WEST_CONNECTED);

        assertFalse(this.game.shouldPositionGiveCityPoints(new Position(0,2)));
        assertFalse(this.game.shouldPositionGiveCityPoints(new Position(0,3)));
        assertFalse(this.game.shouldPositionGiveCityPoints(new Position(1,3)));
        
        
        this.game.getBoard().addTileAtPosition(1, 2, TileSetForTesting.CITY_EAST_AND_WEST_CONNECTED);

        assertFalse(this.game.shouldPositionGiveCityPoints(new Position(0,2)));
        assertFalse(this.game.shouldPositionGiveCityPoints(new Position(1,2)));
        assertFalse(this.game.shouldPositionGiveCityPoints(new Position(0,3)));
        assertFalse(this.game.shouldPositionGiveCityPoints(new Position(1,3)));

        this.game.getBoard().addTileAtPosition(2, 2, TileSetForTesting.CITY_WEST_ONLY);

        assertFalse(this.game.shouldPositionGiveCityPoints(new Position(0,2)));
        assertFalse(this.game.shouldPositionGiveCityPoints(new Position(1,2)));
        assertFalse(this.game.shouldPositionGiveCityPoints(new Position(0,3)));
        assertFalse(this.game.shouldPositionGiveCityPoints(new Position(1,3)));
        assertFalse(this.game.shouldPositionGiveCityPoints(new Position(2,2)));
        
        
        this.game.getBoard().addTileAtPosition(2, 3, TileSetForTesting.CITY_WEST_ONLY);

        assertTrue(this.game.shouldPositionGiveCityPoints(new Position(0,2)));
        assertTrue(this.game.shouldPositionGiveCityPoints(new Position(1,2)));
        assertTrue(this.game.shouldPositionGiveCityPoints(new Position(0,3)));
        assertTrue(this.game.shouldPositionGiveCityPoints(new Position(1,3)));
        assertTrue(this.game.shouldPositionGiveCityPoints(new Position(2,2)));
        assertTrue(this.game.shouldPositionGiveCityPoints(new Position(2,3)));
    }

    @Test
    public void simpleRoadNotClosedTest() throws Exception {
        this.game.getBoard().addTileAtPosition(0,1,TileSetForTesting.ROAD_SOUTH_ONLY);
        assertFalse(this.game.shouldPositionGiveRoadPoints(new Position(0,1)));
    }

    @Test
    public void simpleClosedRoadTest() throws Exception {
        this.game.getBoard().addTileAtPosition(0,1,TileSetForTesting.ROAD_NORTH_SOUTH);
        this.game.getBoard().addTileAtPosition(0,2,TileSetForTesting.ROAD_SOUTH_ONLY);
        assertTrue(this.game.shouldPositionGiveRoadPoints(new Position(0,1)));
    }

    @Test
    public void roadPointsCalculationTest() throws Exception {
        this.game.getBoard().addTileAtPosition(0,1,TileSetForTesting.ROAD_NORTH_SOUTH);
        this.game.getBoard().addTileAtPosition(0,2,TileSetForTesting.ROAD_SOUTH_ONLY);
        assertTrue(this.game.getRoadPointsOfPosition(new Position(0,1)) == 2);
    }



    
}
