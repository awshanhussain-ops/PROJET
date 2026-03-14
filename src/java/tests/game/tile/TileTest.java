package tests.game.tile;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;

import java.util.*;
import game.tile.*;

public class TileTest {

    @Test
    void testFromStringWithoutCentre(){
        Tile tile = Tile.fromString("c-f-r-f");
        assertEquals(TerrainType.CITY, tile.getSide(Direction.NORTH));
        assertEquals(TerrainType.FIELD, tile.getSide(Direction.EAST));
        assertEquals(TerrainType.ROAD, tile.getSide(Direction.SOUTH));
        assertEquals(TerrainType.FIELD, tile.getSide(Direction.WEST));

        assertEquals(CentreFeature.NONE, tile.getCentreFeature());

        Map<Direction, Integer> groups = tile.getCityGroups();
        assertEquals(0, groups.get(Direction.NORTH)); 
        assertEquals(null, groups.get(Direction.EAST));
        assertEquals(null, groups.get(Direction.SOUTH));
        assertEquals(null, groups.get(Direction.WEST));
    }

    @Test
    void testFromStringWithAbbey() {
        Tile tile = Tile.fromString("f-f-f-f:A");
        assertEquals(TerrainType.FIELD, tile.getSide(Direction.NORTH));
        assertEquals(TerrainType.FIELD, tile.getSide(Direction.EAST));
        assertEquals(TerrainType.FIELD, tile.getSide(Direction.SOUTH));
        assertEquals(TerrainType.FIELD, tile.getSide(Direction.WEST));
        assertEquals(CentreFeature.ABBEY, tile.getCentreFeature());
    }

    @Test
    void testFromStringCityGroupsExemple1() {
        Tile tile = Tile.fromString("f-c0-f-c9");
        assertEquals(TerrainType.FIELD, tile.getSide(Direction.NORTH));
        assertEquals(TerrainType.CITY, tile.getSide(Direction.EAST));
        assertEquals(TerrainType.FIELD, tile.getSide(Direction.SOUTH));
        assertEquals(TerrainType.CITY, tile.getSide(Direction.WEST));

        Map<Direction, Integer> groups = tile.getCityGroups();
        assertEquals(null, groups.get(Direction.NORTH)); 
        assertEquals(0, groups.get(Direction.EAST));
        assertEquals(null, groups.get(Direction.SOUTH));
        assertEquals(9, groups.get(Direction.WEST));
    }
}