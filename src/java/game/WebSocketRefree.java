    package game;

   
    import java.nio.ByteBuffer;
    import java.util.ArrayList;
    import java.util.Scanner;

    import java.net.URI;
   
    import org.java_websocket.client.WebSocketClient;
    import org.java_websocket.drafts.Draft;
    import org.java_websocket.handshake.ServerHandshake;




    public class WebSocketRefree extends WebSocketClient {
        
        private ArrayList<String> messages;
        
        public WebSocketRefree(URI serverUri , Draft draft){
            super(serverUri,draft);
        }



        public WebSocketRefree(URI serverUri,ArrayList<String> messages){
            super(serverUri);
            this.messages = messages;
        }
        




        @Override
        public void onOpen(ServerHandshake handshakedata){
            /*send("awshan ENTERS");*/
        }

        @Override
        public void onClose(int code, String reason, boolean remote) {
            System.out.println("closed with exit code " + code + " additional info: " + reason);
        }

        @Override
        public void onMessage(String message) {

            this.messages.add(message);
            System.out.println(message);
        }

        @Override
        public void onMessage(ByteBuffer message) {
            System.out.println("received ByteBuffer");
        }

        @Override
        public void onError(Exception ex) {
            System.err.println("an error occurred:" + ex);
        }


        
        public void sendMessage(String message){
            send(message);
        }

        public ArrayList<String> getMessages(){
            return this.messages;
        }



        

        public static void main(String[] args) throws Exception {
            WebSocketClient c  = new WebSocketRefree(new URI("ws://localhost:3000"),new ArrayList<>());
            
            
            c.connectBlocking();

            c.send(args[0] + " ENTERS");
            Scanner scanner = new Scanner(System.in);
            while (true) {
                String msg = scanner.nextLine();
                c.send(msg);
            }
        }



    }
