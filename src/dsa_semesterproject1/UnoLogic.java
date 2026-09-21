
package dsa_semesterproject1;


import java.util.ArrayList;
import java.util.Random;


public class UnoLogic {
    
    
    
}

 class Cards {

    private String color;
    private String value;

    public Cards(String color, String value) {
        this.color = color;
        this.value = value;
    }
    
    String getColor() {
    return color;
}

String getValue() {
    return value;
}

public String toString() {
   if(color.equalsIgnoreCase("Wild")) {
        if (value.equals("draw 4") || value.equals("+4")) {
            return "wild_draw_4";
        }
        return "wild";
    }
    
    String formattedValue = value;
     if (value.equalsIgnoreCase("Draw 2") || value.equals("+2")) {
        formattedValue = "draw_2";
    } 
     else if (value.equalsIgnoreCase("Skip")) {
        formattedValue = "skip";
    }
     else if (value.equalsIgnoreCase("Reverse")) {
        formattedValue = "reverse";
    }
    
    return color + "_" + formattedValue;
}
    
}

class Deck {

    private CardStack drawPile;
    private CardStack discardPile;
    int TOTAL_CARDS = 108;
    String[] colors = {"Red", "Blue", "Green", "Yellow"};
    
    
    public Deck() {
    drawPile = new CardStack();
    discardPile = new CardStack();
}
    
    void createdeck(){
        for(String color :colors){
            drawPile.push(new Cards(color, "0"));
            for(int i=1;i<=9;i++){
                drawPile.push(new Cards(color,String.valueOf(i)));
                drawPile.push(new Cards(color,String.valueOf(i)));
            }
            drawPile.push(new Cards(color,"Skip"));
            drawPile.push(new Cards(color,"Skip"));
            
            drawPile.push(new Cards(color,"Reverse"));
            drawPile.push(new Cards(color,"Reverse"));
            
            drawPile.push(new Cards(color,"Draw 2"));
            drawPile.push(new Cards(color,"Draw 2"));
    
        }
           for (int i = 0; i < 4; i++) {
            drawPile.push(new Cards("Wild", "Wild"));
            }
           
            for (int i = 0; i < 4; i++) {
            drawPile.push(new Cards("Wild", "+4"));
           }
            
    }
    
    void shuffle(){
        
    Random rand = new Random();
    Cards[] temp = new Cards[108];
    
    int count = 0;
    while (!drawPile.isEmpty()) {
        temp[count++] = drawPile.pop();
    }
                                     
    //   Fisher - Yates  Shuffle
    for (int i = count - 1; i > 0; i--) {
        int j = rand.nextInt(i + 1);

        Cards swap = temp[i];
        temp[i] = temp[j];
        temp[j] = swap;
    }    
         
    for (int i = 0; i < count; i++) {
          drawPile.push(temp[i]);
      }
   }
    
    Cards drawcard(){
        Cards Top=drawPile.pop();
        return Top;
    }
    
    int remaining(){
       return drawPile.remainingcards();    
    }
    
    void discarddeck(){
        while(!drawPile.isEmpty()){
            drawPile.pop();
        }
    }
    
}


class Player {

    private String name;
    ArrayList<Cards> hand;
    
    
    
    public Player(String name) {
        this.name = name;
        hand = new ArrayList<>();
        
    }
    
    String getName() {
    return name;
}

    void addCard(Cards card) {
        if (hand.size() >= 12) {
        System.out.println(name + " already has the maximum of 12 cards.");
        return;
    }

    hand.add(card);
    }

    void removeCard(Cards card) {
        hand.remove(card);
    }

    Cards getCard(int index) {
        return hand.get(index);
    }

    int cardCount() {
        return hand.size();
    }
  
    boolean remainingcards(){
        if(hand.size() ==0){
            return true;
        }
        return false;
    }
    
    
}


 class Game {

    private Deck deck;
    public int currentPlayer;
    private int direction;
    private String currentColor;
    private String currentValue;
    private boolean gameOver;
    Player p;
    Cards topCard;   
    public ArrayList<Player> players = new ArrayList<>();
    private PlayerQueue turns;
    
    public Game() {
        deck = new Deck();
        turns = new PlayerQueue();
        players = new ArrayList<>();
        gameOver = false;
    }
    
void Startgame() {

    deck.createdeck();
    deck.shuffle();

    dealcard();

    do {

        topCard = deck.drawcard();
        System.out.println("Drawn top card = " + topCard);

    } while (topCard != null && topCard.getColor().equalsIgnoreCase("Wild"));

    System.out.println("Final top card = " + topCard);

    if (topCard != null) {
        currentColor = topCard.getColor();
    }
}
 
public boolean playCard(int index) {

    Player player = currentPlayer();

    if (index < 0 || index >= player.hand.size()) {
        return false;
    }

    Cards card = player.hand.get(index);

    if (!validMove(card)) {
        System.out.println("Invalid Move!");
        return false;
    }

    System.out.println("Player = " + player.getName());
    System.out.println("Cards before = " + player.hand.size());

    player.hand.remove(index);

    System.out.println("Cards after = " + player.hand.size());

    if (player.hand.size() == 0) {
        System.out.println("***** WINNER DETECTED *****");
    }

    topCard = card;

    if (card.getColor().equalsIgnoreCase("Wild")) {

        String color = (String) javax.swing.JOptionPane.showInputDialog(
                null,
                "Choose a color:",
                "Wild Card",
                javax.swing.JOptionPane.QUESTION_MESSAGE,
                null,
                new String[]{"Red", "Blue", "Green", "Yellow"},
                "Red");

        if (color == null)
            color = "Red";

        currentColor = color;

    } else {

        currentColor = card.getColor();

    }

    if (card.getValue().equalsIgnoreCase("Skip")) {

        nextTurn();
        nextTurn();

    }

    else if (card.getValue().equalsIgnoreCase("Reverse")) {

        turns.reverse();

        if (turns.playerCount() == 2) {
            nextTurn();
            nextTurn();
        } else {
            nextTurn();
        }

    }

    else if (card.getValue().equalsIgnoreCase("Draw 2")) {

        nextTurn();

        currentPlayer().addCard(deck.drawcard());
        currentPlayer().addCard(deck.drawcard());

        nextTurn();

    }

    else if (card.getColor().equalsIgnoreCase("Wild")
            && card.getValue().equalsIgnoreCase("Wild")) {

        nextTurn();

    }

    else if (card.getColor().equalsIgnoreCase("Wild")
            && card.getValue().equals("+4")) {

        nextTurn();

        for (int i = 0; i < 4; i++) {
            currentPlayer().addCard(deck.drawcard());
        }

        nextTurn();

    }

    else {

        nextTurn();

    }

    return true;
}
 
 public void resetGame() {
   deck = new Deck();

    topCard = null;
    gameOver = false;
    currentColor = "";
    currentValue = "";

    for (Player p : players) {
        p.hand.clear();
    }

    turns = new PlayerQueue();
    for (Player p : players) {
        turns.enqueue(p);
    }
}
    
  Cards startcard() {

    do {
        topCard = deck.drawcard();
    } while (topCard.getColor().equalsIgnoreCase("Wild"));

    return topCard;
}
    
   
    
    
    void dealcard(){
        for(Player p :players){
            for(int i=1;i<=7;i++){
                p.addCard(deck.drawcard());
            }
        }
    }
  Player currentPlayer() {
    return turns.currentPlayer();
}
    void nextTurn() {
        turns.nextTurn();
    }

    void reverseTurn() {
        turns.reverse();
    }

    void skipTurn() {
        turns.skip();
    }

    void drawCard() {

    Cards drawn = deck.drawcard();
    if (drawn == null) {
        System.out.println("Deck is empty!");
        return;
    }
    System.out.println("Drawn card = " + drawn);

    currentPlayer().addCard(drawn);

    System.out.println("Hand size = " + currentPlayer().cardCount());
}
    
 boolean validMove(Cards card) {

    return card.getColor().equalsIgnoreCase(currentColor)|| card.getValue().equalsIgnoreCase(topCard.getValue())|| card.getColor().equalsIgnoreCase("Wild");

}
    
    void drawTwoCard() {
    nextTurn();     
    currentPlayer().addCard(deck.drawcard());
    currentPlayer().addCard(deck.drawcard());

}
    
    void drawFourCard(String chosenColor) {
    currentColor = chosenColor;
    nextTurn();
    for(int i=0;i<4;i++){
        currentPlayer().addCard(deck.drawcard());
    }

}
    
  
    
void createPlayers(int playerCount, String p1, String p2, String p3, String p4) {

    players.clear();
    turns = new PlayerQueue();  

    players.add(new Player(p1));
    players.add(new Player(p2));

    if (playerCount >= 3)
        players.add(new Player(p3));

    if (playerCount == 4)
        players.add(new Player(p4));

    for (Player player : players) {
        turns.enqueue(player);
    }
    //System.out.println("Players created: " + players.size());
    //System.out.println("Current Player: " + currentPlayer());
}
    

}

class CardStack {
    int total=108;
    private int top = -1;
    private Cards[] cards = new Cards[total];

    boolean isEmpty() {
        return top == -1;
    }

    boolean isFull() {
        return top == total-1;
    }

    void push(Cards card) {
        if (isFull()) {
            System.out.println("Stack Full");
            return;
        }

        cards[++top] = card;
    }

    Cards pop() {
        if (isEmpty()) {
            return null;
        }

        return cards[top--];
    }

    Cards peek() {
        if (isEmpty()) {
            return null;
        }

        return cards[top];
    }
    
    int remainingcards(){
        return top+1;
    }
}

class PlayerQueue {

    private Player[] queue = new Player[4];

    private int front = 0;
    private int rear = -1;
    private int size = 0;

    private int direction = 1;   

    boolean isEmpty() {
        return size == 0;
    }

    boolean isFull() {
        return size == queue.length;
    }

    void enqueue(Player player) {

        if (isFull()) {
            System.out.println("Queue Full");
            return;
        }

        rear = (rear + 1) % queue.length;
        queue[rear] = player;
        size++;
    }

   Player currentPlayer() {

    if (isEmpty())
        return null;

    return queue[front];
}

    void nextTurn() {

    if (size == 0)
        return;

    if (direction == 1)
        front = (front + 1) % size;
    else
        front = (front - 1 + size) % size;
}

    void reverse() {
        direction *= -1;
    }

    void skip() {
        nextTurn();
        nextTurn();
    }

    int playerCount() {
        return size;
    }


    
}