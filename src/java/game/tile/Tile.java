package game.tile;

import java.util.*;

public class Tile {

    private Map<Direction, TerrainType> sides;
    private CentreFeature centreFeature;
    private Map<Direction , Integer> cityGroups;
    private Map<Direction , Integer> fieldGroups;
    private Map<Direction , Integer> roadGroups;


    public Tile(TerrainType north, TerrainType east, TerrainType south, TerrainType west,
        CentreFeature centreFeature , Map<Direction, Integer> cityGroups,
        Map<Direction, Integer> fieldGroups, Map<Direction, Integer> roadGroups) {
        sides = new EnumMap<>(Direction.class);
        sides.put(Direction.NORTH, north);
        sides.put(Direction.EAST, east);
        sides.put(Direction.SOUTH, south);
        sides.put(Direction.WEST, west);
        this.centreFeature = centreFeature;
        this.cityGroups = new EnumMap<>(cityGroups);
        this.fieldGroups = new EnumMap<>(fieldGroups);
        this.roadGroups = new EnumMap<>(roadGroups);
    }

    public TerrainType getSide(Direction direction) {
        return sides.get(direction);
    }
    public Map<Direction,Integer> getCityGroups(){
        return this.cityGroups;
    }
    public Map<Direction,Integer> getFieldGroups(){
        return this.fieldGroups;
    }
    public Map<Direction,Integer> getRoadGroups(){
        return this.roadGroups;
    }
    public CentreFeature getCentreFeature() {
        return centreFeature;
    }

    public int getNumberOfRoadSides(){
        int cpt = 0;
        for (Direction d : Direction.values()){
            if (this.sides.get(d) == TerrainType.ROAD){
                cpt ++;
            }
        }
        return cpt;
    }

    public ArrayList<Direction> provideDirectionsOfRoad(){
        ArrayList<Direction> directions = new ArrayList<>();

        for (Direction d : Direction.values()){
            if (this.sides.get(d) == TerrainType.ROAD){
                directions.add(d);
            }
        }
        return directions;
    }

    public boolean isCity(Direction d){
        return this.sides.get(d) == TerrainType.CITY;
    }

    public boolean isRoad(Direction d) {
        return this.sides.get(d) == TerrainType.ROAD;
    }

    public boolean isField(Direction d) {
        return this.sides.get(d) == TerrainType.FIELD;
    }

    public int provideNumberOfCitySides(){
        int cpt = 0;
        for (Direction d : Direction.values()){
            if (this.sides.get(d) == TerrainType.CITY){
                cpt ++;
            }
        }
        return cpt;
    }

    public ArrayList<Direction> provideDirectionsOfCity(){
        ArrayList<Direction> directions = new ArrayList<>();

        for (Direction d : Direction.values()){
            if (this.sides.get(d) == TerrainType.CITY){
                directions.add(d);
            }
        }
        return directions;
    }


    public void rotateTile(){
        TerrainType north = this.getSide(Direction.NORTH);
        int northGroup = this.getCityGroups().get(Direction.NORTH);
        TerrainType east = this.getSide(Direction.EAST);
        int eastGroup = this.getCityGroups().get(Direction.EAST);
        TerrainType south = this.getSide(Direction.SOUTH);
        int southGroup = this.getCityGroups().get(Direction.SOUTH);
        TerrainType west = this.getSide(Direction.WEST);
        int westGroup = this.getCityGroups().get(Direction.WEST);

        this.sides.put(Direction.NORTH, west);
        this.sides.put(Direction.EAST, north);
        this.sides.put(Direction.SOUTH, east);
        this.sides.put(Direction.WEST, south);

        this.cityGroups.put(Direction.NORTH, westGroup);
        this.cityGroups.put(Direction.EAST, northGroup);
        this.cityGroups.put(Direction.SOUTH, eastGroup);
        this.cityGroups.put(Direction.WEST,southGroup );

    }

    public static Tile fromString(String description) {
        description = description.trim();

        // gestion du centre 
        CentreFeature centre = CentreFeature.NONE;
        String[] parts = description.split(":");
        String bordersPart = parts[0];

        // si on a une partie apres ":" on verifie si cest une abbaye
        if (parts.length > 1) {
            if (parts[1].equalsIgnoreCase("A")) {
                centre = CentreFeature.ABBEY;
            }
        }
        // on decoupe les 4 bords de la description 
        String[] borders = bordersPart.split("-");
        if (borders.length != 4){
            throw new IllegalArgumentException("invalid description : " + description);
        }

        // maps pour stocker les terrains et groupes de ville
        Map<Direction, TerrainType> sides = new EnumMap<>(Direction.class);
        Map<Direction, Integer> cityGroups = new EnumMap<>(Direction.class);
        Map<Direction, Integer> fieldGroups = new EnumMap<>(Direction.class);
        Map<Direction, Integer> roadGroups = new EnumMap<>(Direction.class);
        
        Direction[] directions = {
            Direction.NORTH,
            Direction.EAST,
            Direction.SOUTH,
            Direction.WEST
        };

        // analyse de chaque bord
        for (int i=0; i<4; i++){
            String border = borders[i];
            Direction dir = directions[i];
            TerrainType type;

            if (border.contains("c") || border.contains("C")) {
                type = TerrainType.CITY;
                int group = extractNumber(border);
                cityGroups.put(dir, group);
            }
            else if (border.contains("r") || border.contains("s")) {
                type = TerrainType.ROAD;
                int group = extractNumber(border);
                roadGroups.put(dir, group);
            }
            else {
                type = TerrainType.FIELD;
                int group = extractNumber(border);
                fieldGroups.put(dir, group);
            }
            sides.put(dir, type);
        }
        // on cree la tuile 
        return new Tile(
            sides.get(Direction.NORTH),
            sides.get(Direction.EAST),
            sides.get(Direction.SOUTH),
            sides.get(Direction.WEST),
            centre,
            cityGroups,
            fieldGroups,
            roadGroups
        );
    }

    // extrait le numero present dans un bord par exemple pour c1 c'est 1 si aucun numero retourne 0
    private static int extractNumber(String border) {
        String digits = border.replaceAll("\\D", "");
        if (digits.isEmpty()) {
            return 0;
        }
        return Integer.parseInt(digits);
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        int cpt = 0;

        for (Direction d : Direction.values()){
            TerrainType side = this.getSide(d);

            if (side == TerrainType.CITY){
                sb.append("c").append(this.getCityGroups().get(d));
            }

            else if (side == TerrainType.ROAD){
                sb.append("r").append(this.getRoadGroups().get(d));
            }

            else if (side == TerrainType.FIELD){
                sb.append("f").append(this.getFieldGroups().get(d));
            }


            if (cpt<3){
                sb.append("-");
            }
            cpt++;
        }
        if(this.centreFeature == CentreFeature.ABBEY){
            sb.append(":A");
        }
        else if (this.centreFeature == CentreFeature.VILLAGE){
            sb.append(":V");
        }
        
        
        return sb.toString();


    }
}
