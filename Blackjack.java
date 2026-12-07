//deck methods
import java.util.*;


class deckstuff {
    List<Integer> deck = new ArrayList<>(Arrays.asList(10, 7, 10, 3, 11, 6, 2, 10, 5, 9, 4, 8, 10, 7, 3, 11, 6, 2, 10, 5, 9, 4, 8, 10, 7, 3, 11, 6, 2, 10, 5, 9, 4, 8, 10, 10, 7, 3, 11, 6, 2, 10, 5, 9, 4, 8, 10, 10, 7, 3, 11, 6, 2, 10, 5, 9, 4, 8, 10, 7, 3, 11, 6, 2, 10, 5, 9, 4, 8, 10, 7));

    List<Integer> shuffle1 = new ArrayList<>();

    List<Integer> shuffle2 = new ArrayList<>();

    List<Integer> shuffle3 = new ArrayList<>();

    List<Integer> shuffle4 = new ArrayList<>();

    List<Integer> shuffle5 = new ArrayList<>();

    List<Integer> shuffle6 = new ArrayList<>();

    List<Integer> DiscardPile = new ArrayList<>();

    List<Integer> Hand = new ArrayList<>();

    List<Integer> DHand = new ArrayList<>();

    List<Integer> shownDHand = new ArrayList<>();

    List<Integer> cardInPlay = new ArrayList<>();


    int numtoAdd;
    int listtoAdd = 1;
    int valueofhand = 0;
    int valueofDhand = 0;
    boolean handtoDraw = true;
    boolean GAMEOVER = false;
    boolean Stayhand = false;
    /*
    boolean easy = false;
    boolean medium = false;
    boolean hard = false;
     */
    boolean checkRound = false;



    public void shuffle() {
        if (deck.isEmpty()){
            ReturntoDeck();
        }
        while (!deck.isEmpty()){
            numtoAdd = deck.getFirst();
            deck.removeFirst();

            if (listtoAdd == 1) {
                shuffle1.add(numtoAdd);
                break;
            } else if (listtoAdd == 2) {
                shuffle2.add(numtoAdd);
                break;
            } else if (listtoAdd == 3) {
                shuffle3.add(numtoAdd);
                break;
            } else if (listtoAdd == 4) {
                shuffle4.add(numtoAdd);
                break;
            } else if (listtoAdd == 5) {
                shuffle5.add(numtoAdd);
                break;
            } else if (listtoAdd == 6) {
                shuffle6.add(numtoAdd);
                break;
            }
            listtoAdd += 1;

            if (listtoAdd > 6) {
                listtoAdd = 1;
            }
        }


        shuffle1.addAll(deck);
        shuffle2.addAll(deck);
        shuffle3.addAll(deck);
        shuffle4.addAll(deck);
        shuffle5.addAll(deck);
        shuffle6.addAll(deck);

    }



    public void ReturntoDeck() {
        DiscardPile.addAll(cardInPlay);
            deck.addAll(DiscardPile);
            DiscardPile.clear();



    }
    public void draw() {
        if (deck.isEmpty() || DiscardPile.size() > 20){
            System.out.println("the deck is empty mijo I will shuffle it for u");
            //System.out.println(DiscardPile);
            //System.out.println(deck);
            ReturntoDeck();
            shuffle();
        }
        else if (!handtoDraw){
            numtoAdd = deck.getFirst();
            deck.removeFirst();
            DHand.add(numtoAdd);
            cardInPlay.add(numtoAdd);
            if (!DHand.isEmpty()) {
                shownDHand.add(numtoAdd);
            }
            if (Objects.equals(DHand, shownDHand)){
                shownDHand.removeFirst();
                //System.out.println(DHand);
                //System.out.println(shownDHand);
            }

    }
        else if(handtoDraw){
            numtoAdd = deck.getFirst();
            deck.removeFirst();
            Hand.add(numtoAdd);
            cardInPlay.add(numtoAdd);
            calculatehand();
        }

}
 public void randomshuffle(){
     Random random = new Random();
     int shufflenum = random.nextInt(25);
     for (int i = 0; i < shufflenum; i++) {
         shuffle();
     }

 }
    public void Stay(){
        handtoDraw = false;
        Stayhand = true;
    }
    public void DStay(){
        handtoDraw = true;
        checkRound = true;
    }
    public void startgame(){
        handtoDraw = true;
        Stayhand = false;
        draw();
        draw();
        handtoDraw = false;
        draw();
        draw();
        handtoDraw = true;
        calculatehand();
    }
    public void display(){
        if (DHand.isEmpty() || Hand.isEmpty()){
            System.out.println("Not printing that mijo");
        }
        else {
            System.out.println("Dealers shown hand is " + shownDHand);
            System.out.println(" Your hand is" + Hand);
            System.out.println("your hand's value is " + valueofhand);
        }
    }
    public void calculatehand(){
        valueofhand = Hand.stream().reduce(0, Integer::sum);
        valueofDhand = DHand.stream().reduce(0, Integer::sum);
        if (valueofhand > 21 && Hand.contains(11)){
            valueofhand -= 10;
        }if (valueofDhand > 21 && DHand.contains(11)){
            valueofDhand -= 10;
        }
        }
    public void clearlists(){
        valueofhand = 0;
        valueofDhand = 0;
        Hand.clear();
        DHand.clear();
        shownDHand.clear();
        DiscardPile.addAll(cardInPlay);
        //System.out.println(DiscardPile);
        //System.out.println(deck);
        cardInPlay.clear();

    }
    }



public class Blackjack {
    public static void main(String[] args) {
    deckstuff deck = new deckstuff();
        Scanner scOBJ = new Scanner(System.in);
        String answer;
    boolean gamestart = true;

    while (gamestart){

        System.out.println("would U like to start a round? (y/n)");
        answer = scOBJ.nextLine();
        if (answer.equals("y")){
            deck.randomshuffle();
            deck.startgame();
            deck.display();
            while (!deck.Stayhand){
                System.out.println("Hit or stay?(h/s)");
                answer = scOBJ.nextLine();
                if (answer.equals("h")){
                    deck.draw();
                    deck.display();
                    deck.calculatehand();
                    if (deck.valueofhand > 21){
                        System.out.println("your hand's value was " + deck.valueofhand);
                        System.out.println("The dealers hand was " +deck.DHand);
                        System.out.print("You lost mijo ");
                        deck.clearlists();
                        break;
                    } else if (deck.valueofhand == 21) {
                        System.out.println("You Won!!");
                        deck.clearlists();
                        break;
                    }

                }
                else if (answer.equals("s")){
                    deck.Stay();

                }
                else {
                    System.out.println("Invalid mijo");
                }
            }
            while (deck.Stayhand) {
                deck.calculatehand();
                if (deck.valueofDhand < 21 && deck.valueofDhand < deck.valueofhand){
                    deck.draw();
                    deck.display();
                    deck.calculatehand();
                }
                else if (deck.valueofDhand == 21){
                    System.out.println("The dealer won mijo");
                    System.out.println("The dealers hand value was " + deck.valueofDhand);
                    System.out.println("The dealers hand was " +deck.DHand);
                    deck.clearlists();
                    break;
                }else if (deck.valueofDhand > 21) {
                    System.out.println("You won!!");
                    System.out.println("The dealers hand value was " + deck.valueofDhand);
                    System.out.println("The dealers hand was " +deck.DHand);
                    deck.clearlists();
                    break;
                }
                else if (deck.valueofDhand > deck.valueofhand) {
                    System.out.println("The dealer won mijo");
                    System.out.println("The dealers hand value was " + deck.valueofDhand);
                    System.out.println("The dealers hand was " + deck.DHand);
                    deck.clearlists();
                    break;
                }else if (deck.valueofDhand == deck.valueofhand) {
                    System.out.println("It was a tie");
                    System.out.println("The dealers hand value was " + deck.valueofDhand);
                    System.out.println("The dealers hand was " + deck.DHand);
                    deck.clearlists();
                    break;
                }
            }

        }
        else if (answer.equals("n")){
            gamestart = false;
        }
        else{
            System.out.println("Invalid response please enter another one");
        }
    }

    }
}





