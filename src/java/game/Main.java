package game;
import java.net.URI;
import java.util.ArrayList;
import game.*;
import game.Player;
import game.WebSocketRefree;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Scanner;

import java.net.URI;
   
import org.java_websocket.client.WebSocketClient;
import org.java_websocket.drafts.Draft;
import org.java_websocket.handshake.ServerHandshake;
import game.WebSocketRefree;
public class Main {


    public static void main(String[] args) throws Exception{
        ArrayList<String> messages = new ArrayList<>();
        Game game = new Game(new URI("ws://localhost:3000"));
        game.playGame();





        

        
       
        
        
    }
}