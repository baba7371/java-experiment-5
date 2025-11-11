import java.util.ArrayList;
import java.util.Collection;
import java.util.Scanner;
class Card {
    String symbol;
    String value;
    Card(String symbol, String value) {
        this.symbol = symbol;
        this.value = value;
    }
    @Override
    public String toString() {
        return symbol + " - " + value;
    }
}
class CardGenerator extends Thread {
    private final String symbol;
    private final String[] values;
    private final Collection<Card> deck;
    CardGenerator(String symbol, String[] values, Collection<Card> deck) {
        this.symbol = symbol;
        this.values = values;
        this.deck = deck;
    }
    @Override
    public void run() {
        for (String value : values) {
            synchronized (deck) {
                deck.add(new Card(symbol, value));
            }
            try {
                Thread.sleep(5); 
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
        }
    }
}
public class Main {
    public static void main(String[] args) {
        Collection<Card> deck = new ArrayList<>();
        String[] symbols = {"Spades", "Hearts", "Clubs", "Diamonds"};
        String[] values = {"Ace", "2", "3", "4", "5", "6", "7", "8", "9", "10", "Jack", "Queen", "King"};
        Thread[] threads = new Thread[symbols.length];
        for (int i = 0; i < symbols.length; i++) {
            threads[i] = new CardGenerator(symbols[i], values, deck);
            threads[i].start();
        }
        for (Thread t : threads) {
            try {
                t.join();
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
        }
        Scanner sc = new Scanner(System.in);
        String inputSymbol = sc.nextLine().trim();
        sc.close();
        boolean valid = false;
        for (String sym : symbols) {
            if (sym.equalsIgnoreCase(inputSymbol)) {
                valid = true;
                for (Card c : deck) {
                    if (c.symbol.equalsIgnoreCase(inputSymbol)) {
                        System.out.println(c);
                    }
                }
                break;
            }
        }
        if (!valid) {
            System.out.println("Invalid symbol entered.");
        }
    }
}
