package game;

import java.util.ArrayList;


import game.tile.*;

import java.net.URI;
import java.security.InvalidParameterException;
public class GameRefree {

    private Player currentPlayer;
    private WebSocketRefree wsr;
    private ArrayList<String> messages;
    private Game game;
    private Tile offeredTile;

    private static long TIMEOUT = 60000;


    public GameRefree(URI address){

        this.messages = new ArrayList<>();
        this.wsr = new WebSocketRefree(address, messages);
        try{
            this.connectGameRefreeToReflector();
        }
        catch(InterruptedException e){

        }
        this.game = createGameWithAcceptedPlayers();

        this.wsr.send("ref ENTERS");



    }



    public Game createGameWithAcceptedPlayers(){
        ArrayList<Player> players = new ArrayList<>();
        for (String s : messages){
            if (s.split(" ")[1].equals("ENTERS")){
                players.add(new Player(s.split(" ")[0]));
            }
        }

        return new Game(players);
    }


    public void connectGameRefreeToReflector() throws InterruptedException{
        this.wsr.connectBlocking();

    }


    public void sendListOfAcceptedPlayers(){

        for (Player p : this.game.getPlayerList()){
            this.wsr.send("ref ELECTS player " + p.getName());
        }

    }


    public void clearMessages(){
        this.messages.clear();
    }



    public void acceptTurn(String turnToAccept){
        this.wsr.send("ref ACCEPTS turn from " + this.currentPlayer.getName());   
    }


    public void givePoints(int pointsToGive){
        this.wsr.send("ref GIVES" + pointsToGive + " points");
    }


    public String getLastMessageFromCurrentPlayer(){
        for (int i = this.messages.size()-1; i>=0 ;i--){
            String message = this.messages.get(i);
            String sender = message.split(" ")[0];
            if (sender.equals(currentPlayer.getName())){
                return message;
            }
        }

        return null;
    }
    public ArrayList<Player> waitAndGiveListOfPlayers(int ms){
            
        ArrayList<Player> players = new ArrayList<>();
        this.clearMessages();
        this.wsr.send("ref WAITS " + ms/1000 + "seconds for players to join");
        try{
            Thread.sleep(ms);    
        }
        catch(InterruptedException e){
                
            System.out.println(e.getMessage());
        }
        for (String s : messages){
            if (s.contains("ENTERS")){
                players.add(new Player(s.split(" ")[0]));
            }
        }
        return players;
    }

    public void sendNumberOfPointsOfAllPlayers(){
        for (Player p : this.game.getPlayerList()){
            this.wsr.send("ref RECAP " + p.getName() + " Score " + p.getScore());
        } 
    }

    public void sendPointsScoredAfterTurn(int points){
        this.wsr.send("ref SCORES " + this.currentPlayer.getName() + " " + points);
    }

    public void sendGivePointsToPlayer(Player p,int points){
        this.wsr.send("ref SCORES " + p.getName() + " " +  points);
    }


    public String waitForCurrentPlayerTurnAndGetMessage(){
        long start = System.currentTimeMillis();
        while(System.currentTimeMillis() - start < TIMEOUT){
            if (this.getLastMessageFromCurrentPlayer() != null){
                return this.getLastMessageFromCurrentPlayer();
            }
            try{
                Thread.sleep(50);
            }
            catch(InterruptedException e){
                System.out.println(e.getMessage());
            }
            
        }
        

        return null;
    }



    public void OfferTileToCurrentPlayer(Tile t){
        this.wsr.send("ref OFFERS " + this.currentPlayer + " " + t.toString());
        this.offeredTile = t;
    }


    public Tile checkForRotateTileMessage(){
        
        
        for (int i = messages.size()-1 ; i >=0 ; i--){
            String message = messages.get(i);
            String[] parts = message.split(" ");

            if (parts[0].equals(this.currentPlayer.getName()) && parts[1].equals("ROTATE")){
                this.offeredTile.rotateTile();
            }
        }

        return offeredTile;
    }




    public Placement getLastPlaceTileMessageFromCurrentPlayerWhileAllowingToRotateTile(){
        long start = System.currentTimeMillis();
        while(System.currentTimeMillis() - start < TIMEOUT){
            


            for (int i = this.messages.size()-1 ; i >=0 ; i--){
                String message = messages.get(i);
                String[] parts = message.split(getLastMessageFromCurrentPlayer());

                if (!parts[0].equals(this.currentPlayer.getName())){
                    continue;
                }

                if (parts[1].equals("ROTATE")){
                    this.offeredTile.rotateTile();
                }
                else if (parts[1].equals("PLACES") &&  isPlacesMessageWellFormated(message)){
                    
                    String[] position = parts[2].split(":");

                    String direction = parts[3];
                    Direction d;
                    switch (direction) {
                        case "NORTH":
                            d = Direction.NORTH;
                            break;
                        case "EAST":
                            d = Direction.EAST;
                            break;
                        case "SOUTH":
                            d = Direction.SOUTH;
                            break;
                        case "WEST":
                            d = Direction.WEST;
                        default:
                            d = null;
                        }
                        return new Placement(offeredTile, new Position(Integer.parseInt(position[0]),Integer.parseInt(position[1])), d);
                }

            }




            this.clearMessages();

            try{
                Thread.sleep(50);
            }
            catch(InterruptedException e){
                System.out.println(e.getMessage());
            }
            this.clearMessages();
            
        }
        

        return null;
    }

    public static Placement createPlacementFromPlaceMessage(Tile t,String message) throws InvalidParameterException{
        if (!isPlacesMessageWellFormated(message)){
            throw new InvalidParameterException("le message n'est pas un message de placement valide");
        }

        String[] parts = message.split(" ");

        String[] posParts = parts[2].split(":");

        int x = Integer.parseInt(posParts[0]);

        int y = Integer.parseInt(posParts[1]);

        Position pos = new Position(x, y);

        return new Placement(t, pos, null);




    }



    public static boolean isPlacesMessageWellFormated(String message){

        if (message == null) return false;

        String[] parts = message.split(" ");

        if (parts.length < 3) return false;

        if (!parts[1].equals("PLACES")){
            return false;
        }

        String position = parts[2];

        String[] posParts = position.split(":");

        if (posParts.length <2 || posParts.length >2){
            return false;
        }

        try{
            Integer.parseInt(posParts[0]);
            Integer.parseInt(posParts[1]);

        }
        catch (NumberFormatException e){
            return false;
        }
        String meeple = posParts[3];
        return  meeple.equals("NONE") || meeple.equals("NORTH") || meeple.equals("EAST") || meeple.equals("SOUTH") || meeple.equals("WEST");





    }








    
}
