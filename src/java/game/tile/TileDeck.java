package game.tile;

import java.util.Collections;
import java.util.Stack;

public class TileDeck {
    

    private Stack<Tile> deck;

    public TileDeck(){
        
        this.deck = new Stack<>();

        this.deck.add(Tile.fromString("f-f-f-f:A"));
        this.deck.add(Tile.fromString("f-f-f-f:A"));
        this.deck.add(Tile.fromString("f-f-f-f:A"));
        this.deck.add(Tile.fromString("f-f-f-f:A"));
    
        this.deck.add(Tile.fromString("r-f-f-f:A"));
        this.deck.add(Tile.fromString("f-r-f-f:A"));
    
        this.deck.add(Tile.fromString("c1-c1-c1-c1"));
        this.deck.add(Tile.fromString("c1-c1-c1-c1"));
        this.deck.add(Tile.fromString("c1-c1-c1-c1"));
    
        this.deck.add(Tile.fromString("c1-c1-c1-f"));
        this.deck.add(Tile.fromString("c1-c1-c1-f"));
        this.deck.add(Tile.fromString("c1-c1-c1-f"));
    
    
        this.deck.add(Tile.fromString("c1-c1-f-f"));
        this.deck.add(Tile.fromString("c1-c1-f-f"));
        this.deck.add(Tile.fromString("c1-c1-f-f"));
        this.deck.add(Tile.fromString("c1-c1-f-f"));
        this.deck.add(Tile.fromString("c1-c1-f-f"));
    
        this.deck.add(Tile.fromString("c1-f-c2-f"));
        this.deck.add(Tile.fromString("c1-f-c2-f"));
        this.deck.add(Tile.fromString("c1-f-c2-f"));
    
        this.deck.add(Tile.fromString("c1-r-f-r"));
        this.deck.add(Tile.fromString("c1-r-f-r"));
        this.deck.add(Tile.fromString("c1-r-f-r"));
        this.deck.add(Tile.fromString("c1-r-f-r"));
    
    
        this.deck.add(Tile.fromString("r-f-r-f"));
        this.deck.add(Tile.fromString("r-f-r-f"));
        this.deck.add(Tile.fromString("r-f-r-f"));
        this.deck.add(Tile.fromString("r-f-r-f"));
        this.deck.add(Tile.fromString("r-f-r-f"));
        this.deck.add(Tile.fromString("r-f-r-f"));
        this.deck.add(Tile.fromString("r-f-r-f"));
        this.deck.add(Tile.fromString("r-f-r-f"));

        this.deck.add(Tile.fromString("r-r-f-f"));
        this.deck.add(Tile.fromString("r-r-f-f"));
        this.deck.add(Tile.fromString("r-r-f-f"));
        this.deck.add(Tile.fromString("r-r-f-f"));
        this.deck.add(Tile.fromString("r-r-f-f"));
        this.deck.add(Tile.fromString("r-r-f-f"));
        this.deck.add(Tile.fromString("r-r-f-f"));
        this.deck.add(Tile.fromString("r-r-f-f"));
        this.deck.add(Tile.fromString("r-r-f-f"));
    
    
        this.deck.add(Tile.fromString("r-r-r-f"));
        this.deck.add(Tile.fromString("r-r-r-f"));
        this.deck.add(Tile.fromString("r-r-r-f"));
        this.deck.add(Tile.fromString("r-r-r-f"));

    
        this.deck.add(Tile.fromString("r-r-r-r"));
    
        this.deck.add(Tile.fromString("c1-f-f-f"));
        this.deck.add(Tile.fromString("c1-f-f-f"));
        this.deck.add(Tile.fromString("c1-f-f-f"));

        this.deck.add(Tile.fromString("c1-c1-r-f"));
        this.deck.add(Tile.fromString("c1-c1-r-f"));
        this.deck.add(Tile.fromString("c1-c1-r-f"));

        this.deck.add(Tile.fromString("c1-r-r-f"));
        this.deck.add(Tile.fromString("c1-r-r-f"));

        this.deck.add(Tile.fromString("c1-f-r-f"));
        this.deck.add(Tile.fromString("c1-f-r-f"));
        this.deck.add(Tile.fromString("c1-f-r-f"));
    
        this.deck.add(Tile.fromString("f-f-f-f"));
        this.deck.add(Tile.fromString("f-f-f-f"));
        this.deck.add(Tile.fromString("f-f-f-f"));
        this.deck.add(Tile.fromString("f-f-f-f"));
        this.deck.add(Tile.fromString("f-f-f-f"));

        Collections.shuffle(this.deck);

        
    }


    public boolean isDeckEmpty(){
        return this.deck.empty();
    }



    public void addTile(Tile t){
        this.deck.push(t);
    }

    public Tile peekTile(){
        return this.deck.peek();
    }


    public Tile popTile(){
        return this.deck.pop();
    }








}
