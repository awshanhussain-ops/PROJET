package tests.game;
import java.util.EnumMap;
import java.util.Map;

import game.tile.*;

public class TileSetForTesting {

    public static final Tile CITY_NORTH_ONLY = generateNorthOnlyTile();
    

    private static  Tile generateNorthOnlyTile(){

        Map<Direction,Integer> cityGroups = new EnumMap<>(Direction.class);
        Map<Direction,Integer> fieldGroups = new EnumMap<>(Direction.class);
        Map<Direction,Integer> roadGroups = new EnumMap<>(Direction.class);

        cityGroups.put(Direction.NORTH, 0);
        cityGroups.put(Direction.EAST, -1);
        cityGroups.put(Direction.SOUTH, -1);
        cityGroups.put(Direction.WEST, -1);

        fieldGroups.put(Direction.NORTH, -1);
        fieldGroups.put(Direction.EAST, 0);
        fieldGroups.put(Direction.SOUTH, 0);
        fieldGroups.put(Direction.WEST, 0);

        roadGroups.put(Direction.NORTH, -1);
        roadGroups.put(Direction.EAST, -1);
        roadGroups.put(Direction.SOUTH, -1);
        roadGroups.put(Direction.WEST, -1);


        return new Tile(
            TerrainType.CITY,
            TerrainType.FIELD,
            TerrainType.FIELD,
            TerrainType.FIELD,
            CentreFeature.NONE,
            cityGroups,
            fieldGroups,
            roadGroups
        );
    }

    public static final Tile CITY_SOUTH_ONLY = generateSouthOnlyTile();

    private static  Tile generateSouthOnlyTile(){

        Map<Direction,Integer> cityGroups = new EnumMap<>(Direction.class);
        Map<Direction,Integer> fieldGroups = new EnumMap<>(Direction.class);
        Map<Direction,Integer> roadGroups = new EnumMap<>(Direction.class);

        cityGroups.put(Direction.NORTH, -1);
        cityGroups.put(Direction.EAST, -1);
        cityGroups.put(Direction.SOUTH, 0);
        cityGroups.put(Direction.WEST, -1);

        fieldGroups.put(Direction.NORTH, -1);
        fieldGroups.put(Direction.EAST, 0);
        fieldGroups.put(Direction.SOUTH, 0);
        fieldGroups.put(Direction.WEST, 0);

        roadGroups.put(Direction.NORTH, -1);
        roadGroups.put(Direction.EAST, -1);
        roadGroups.put(Direction.SOUTH, -1);
        roadGroups.put(Direction.WEST, -1);


        return new Tile(
            TerrainType.FIELD,
            TerrainType.FIELD,
            TerrainType.CITY,
            TerrainType.FIELD,
            CentreFeature.NONE,
            cityGroups,
            fieldGroups,
            roadGroups
        );
    }

    public static final Tile CITY_EAST_ONLY = generateEastOnlyTile();


    private static  Tile generateEastOnlyTile(){

        Map<Direction,Integer> cityGroups = new EnumMap<>(Direction.class);
        Map<Direction,Integer> fieldGroups = new EnumMap<>(Direction.class);
        Map<Direction,Integer> roadGroups = new EnumMap<>(Direction.class);

        cityGroups.put(Direction.NORTH, -1);
        cityGroups.put(Direction.EAST, 0);
        cityGroups.put(Direction.SOUTH, -1);
        cityGroups.put(Direction.WEST, -1);

        fieldGroups.put(Direction.NORTH, -1);
        fieldGroups.put(Direction.EAST, 0);
        fieldGroups.put(Direction.SOUTH, 0);
        fieldGroups.put(Direction.WEST, 0);

        roadGroups.put(Direction.NORTH, -1);
        roadGroups.put(Direction.EAST, -1);
        roadGroups.put(Direction.SOUTH, -1);
        roadGroups.put(Direction.WEST, -1);

        return new Tile(
            TerrainType.FIELD,
            TerrainType.CITY,
            TerrainType.FIELD,
            TerrainType.FIELD,
            CentreFeature.NONE,
            cityGroups,
            fieldGroups,
            roadGroups
        );
    }

    public static final Tile CITY_WEST_ONLY = generateWestOnlyTile();

    private static  Tile generateWestOnlyTile(){

        Map<Direction,Integer> cityGroups = new EnumMap<>(Direction.class);
        Map<Direction,Integer> fieldGroups = new EnumMap<>(Direction.class);
        Map<Direction,Integer> roadGroups = new EnumMap<>(Direction.class);

        cityGroups.put(Direction.NORTH, -1);
        cityGroups.put(Direction.EAST, -1);
        cityGroups.put(Direction.SOUTH, -1);
        cityGroups.put(Direction.WEST, 0);

        fieldGroups.put(Direction.NORTH, -1);
        fieldGroups.put(Direction.EAST, 0);
        fieldGroups.put(Direction.SOUTH, 0);
        fieldGroups.put(Direction.WEST, 0);

        roadGroups.put(Direction.NORTH, -1);
        roadGroups.put(Direction.EAST, -1);
        roadGroups.put(Direction.SOUTH, -1);
        roadGroups.put(Direction.WEST, -1);


       return new Tile(
            TerrainType.FIELD,
            TerrainType.FIELD,
            TerrainType.FIELD,
            TerrainType.CITY,
            CentreFeature.NONE,
            cityGroups,
            fieldGroups,
            roadGroups
        );
    }

    public static final Tile CITY_NORTH_AND_SOUTH_CONNECTED = generateNorthAndSouthConnectedTile();

    private static  Tile generateNorthAndSouthConnectedTile(){

        Map<Direction,Integer> cityGroups = new EnumMap<>(Direction.class);
        Map<Direction,Integer> fieldGroups = new EnumMap<>(Direction.class);
        Map<Direction,Integer> roadGroups = new EnumMap<>(Direction.class);

        cityGroups.put(Direction.NORTH, 0);
        cityGroups.put(Direction.EAST, -1);
        cityGroups.put(Direction.SOUTH, 0);
        cityGroups.put(Direction.WEST, -1);

        fieldGroups.put(Direction.NORTH, -1);
        fieldGroups.put(Direction.EAST, 0);
        fieldGroups.put(Direction.SOUTH, 0);
        fieldGroups.put(Direction.WEST, 0);

        roadGroups.put(Direction.NORTH, -1);
        roadGroups.put(Direction.EAST, -1);
        roadGroups.put(Direction.SOUTH, -1);
        roadGroups.put(Direction.WEST, -1);

        return new Tile(
            TerrainType.CITY,
            TerrainType.FIELD,
            TerrainType.CITY,
            TerrainType.FIELD,
            CentreFeature.NONE,
            cityGroups,
            fieldGroups,
            roadGroups
        );
    }


    public static final Tile CITY_EAST_AND_WEST_CONNECTED = generateEastAndWestConnectedTile();

    private static  Tile generateEastAndWestConnectedTile(){

        Map<Direction,Integer> cityGroups = new EnumMap<>(Direction.class);
        Map<Direction,Integer> fieldGroups = new EnumMap<>(Direction.class);
        Map<Direction,Integer> roadGroups = new EnumMap<>(Direction.class);

        cityGroups.put(Direction.NORTH, -1);
        cityGroups.put(Direction.EAST, 0);
        cityGroups.put(Direction.SOUTH, -1);
        cityGroups.put(Direction.WEST, 0);

        fieldGroups.put(Direction.NORTH, -1);
        fieldGroups.put(Direction.EAST, 0);
        fieldGroups.put(Direction.SOUTH, 0);
        fieldGroups.put(Direction.WEST, 0);

        roadGroups.put(Direction.NORTH, -1);
        roadGroups.put(Direction.EAST, -1);
        roadGroups.put(Direction.SOUTH, -1);
        roadGroups.put(Direction.WEST, -1);


         return new Tile(
            TerrainType.FIELD,
            TerrainType.CITY,
            TerrainType.FIELD,
            TerrainType.CITY,
            CentreFeature.NONE,
            cityGroups,
            fieldGroups,
            roadGroups
        );
    }


    public static final Tile CITY_NORTH_AND_SOUTH_DISCONNECTED = generateNorthAndSouthDisconnectedTile();

    private static  Tile generateNorthAndSouthDisconnectedTile(){

        Map<Direction,Integer> cityGroups = new EnumMap<>(Direction.class);
        Map<Direction,Integer> fieldGroups = new EnumMap<>(Direction.class);
        Map<Direction,Integer> roadGroups = new EnumMap<>(Direction.class);

        cityGroups.put(Direction.NORTH, 0);
        cityGroups.put(Direction.EAST, -1);
        cityGroups.put(Direction.SOUTH, 1);
        cityGroups.put(Direction.WEST, -1);

        fieldGroups.put(Direction.NORTH, -1);
        fieldGroups.put(Direction.EAST, 0);
        fieldGroups.put(Direction.SOUTH, 0);
        fieldGroups.put(Direction.WEST, 0);

        roadGroups.put(Direction.NORTH, -1);
        roadGroups.put(Direction.EAST, -1);
        roadGroups.put(Direction.SOUTH, -1);
        roadGroups.put(Direction.WEST, -1);

        return new Tile(
            TerrainType.CITY,
            TerrainType.FIELD,
            TerrainType.CITY,
            TerrainType.FIELD,
            CentreFeature.NONE,
            cityGroups,
            fieldGroups,
            roadGroups
        );
    }


    public static final Tile CITY_EAST_AND_WEST_DISCONNECTED = generateEastAndWestDisconnectedTile();

    private static  Tile generateEastAndWestDisconnectedTile(){

        Map<Direction,Integer> cityGroups = new EnumMap<>(Direction.class);
        Map<Direction,Integer> fieldGroups = new EnumMap<>(Direction.class);
        Map<Direction,Integer> roadGroups = new EnumMap<>(Direction.class);

        cityGroups.put(Direction.NORTH, -1);
        cityGroups.put(Direction.EAST, 0);
        cityGroups.put(Direction.SOUTH, -1);
        cityGroups.put(Direction.WEST, 1);

        fieldGroups.put(Direction.NORTH, -1);
        fieldGroups.put(Direction.EAST, 0);
        fieldGroups.put(Direction.SOUTH, 0);
        fieldGroups.put(Direction.WEST, 0);

        roadGroups.put(Direction.NORTH, -1);
        roadGroups.put(Direction.EAST, -1);
        roadGroups.put(Direction.SOUTH, -1);
        roadGroups.put(Direction.WEST, -1);

        return new Tile(
            TerrainType.FIELD,
            TerrainType.CITY,
            TerrainType.FIELD,
            TerrainType.CITY,
            CentreFeature.NONE,
            cityGroups,
            fieldGroups,
            roadGroups
        );
    }

    public static final Tile CITY_NORTH_AND_EAST_CONNECTED = generateNorthAndEastConnectedTile();

    private static  Tile generateNorthAndEastConnectedTile(){

        Map<Direction,Integer> cityGroups = new EnumMap<>(Direction.class);
        Map<Direction,Integer> fieldGroups = new EnumMap<>(Direction.class);
        Map<Direction,Integer> roadGroups = new EnumMap<>(Direction.class);

        cityGroups.put(Direction.NORTH, 0);
        cityGroups.put(Direction.EAST, 0);
        cityGroups.put(Direction.SOUTH, -1);
        cityGroups.put(Direction.WEST, -1);

        fieldGroups.put(Direction.NORTH, -1);
        fieldGroups.put(Direction.EAST, 0);
        fieldGroups.put(Direction.SOUTH, 0);
        fieldGroups.put(Direction.WEST, 0);

        roadGroups.put(Direction.NORTH, -1);
        roadGroups.put(Direction.EAST, -1);
        roadGroups.put(Direction.SOUTH, -1);
        roadGroups.put(Direction.WEST, -1);

       return new Tile(
            TerrainType.CITY,
            TerrainType.CITY,
            TerrainType.FIELD,
            TerrainType.FIELD,
            CentreFeature.NONE,
            cityGroups,
            fieldGroups,
            roadGroups
        );
    }
    public static final Tile CITY_EAST_AND_SOUTH_CONNECTED = generateEastAndSouthConnectedTile();

    private static  Tile generateEastAndSouthConnectedTile(){

        Map<Direction,Integer> cityGroups = new EnumMap<>(Direction.class);
        Map<Direction,Integer> fieldGroups = new EnumMap<>(Direction.class);
        Map<Direction,Integer> roadGroups = new EnumMap<>(Direction.class);


        cityGroups.put(Direction.NORTH, -1);
        cityGroups.put(Direction.EAST, 0);
        cityGroups.put(Direction.SOUTH, 0);
        cityGroups.put(Direction.WEST, -1);

        fieldGroups.put(Direction.NORTH, -1);
        fieldGroups.put(Direction.EAST, 0);
        fieldGroups.put(Direction.SOUTH, 0);
        fieldGroups.put(Direction.WEST, 0);

        roadGroups.put(Direction.NORTH, -1);
        roadGroups.put(Direction.EAST, -1);
        roadGroups.put(Direction.SOUTH, -1);
        roadGroups.put(Direction.WEST, -1);

        return new Tile(
            TerrainType.FIELD,
            TerrainType.CITY,
            TerrainType.CITY,
            TerrainType.FIELD,
            CentreFeature.NONE,
            cityGroups,
            fieldGroups,
            roadGroups
        );
    }


    public static final Tile ROAD_NORTH_SOUTH = generateRoadNorthSouth();

    private static Tile generateRoadNorthSouth(){

        Map<Direction,Integer> cityGroups = new EnumMap<>(Direction.class);
        Map<Direction,Integer> fieldGroups = new EnumMap<>(Direction.class);
        Map<Direction,Integer> roadGroups = new EnumMap<>(Direction.class);

        cityGroups.put(Direction.NORTH,-1);
        cityGroups.put(Direction.EAST,-1);
        cityGroups.put(Direction.SOUTH,-1);
        cityGroups.put(Direction.WEST,-1);

        fieldGroups.put(Direction.NORTH,0);
        fieldGroups.put(Direction.EAST,0);
        fieldGroups.put(Direction.SOUTH,0);
        fieldGroups.put(Direction.WEST,0);

        roadGroups.put(Direction.NORTH,0);
        roadGroups.put(Direction.EAST,-1);
        roadGroups.put(Direction.SOUTH,0);
        roadGroups.put(Direction.WEST,-1);

        return new Tile(
            TerrainType.ROAD,
            TerrainType.FIELD,
            TerrainType.ROAD,
            TerrainType.FIELD,
            CentreFeature.NONE,
            cityGroups,
            fieldGroups,
            roadGroups
        );
    }

    public static final Tile ROAD_SOUTH_ONLY = generateRoadSouthOnly();

    private static Tile generateRoadSouthOnly(){

        Map<Direction,Integer> cityGroups = new EnumMap<>(Direction.class);
        Map<Direction,Integer> fieldGroups = new EnumMap<>(Direction.class);
        Map<Direction,Integer> roadGroups = new EnumMap<>(Direction.class);

        cityGroups.put(Direction.NORTH,-1);
        cityGroups.put(Direction.EAST,-1);
        cityGroups.put(Direction.SOUTH,-1);
        cityGroups.put(Direction.WEST,-1);

        fieldGroups.put(Direction.NORTH,0);
        fieldGroups.put(Direction.EAST,0);
        fieldGroups.put(Direction.SOUTH,0);
        fieldGroups.put(Direction.WEST,0);

        roadGroups.put(Direction.NORTH,-1);
        roadGroups.put(Direction.EAST,-1);
        roadGroups.put(Direction.SOUTH,0);
        roadGroups.put(Direction.WEST,-1);

        return new Tile(
            TerrainType.FIELD,
            TerrainType.FIELD,
            TerrainType.ROAD,
            TerrainType.FIELD,
            CentreFeature.NONE,
            cityGroups,
            fieldGroups,
            roadGroups
        );
    }


}
