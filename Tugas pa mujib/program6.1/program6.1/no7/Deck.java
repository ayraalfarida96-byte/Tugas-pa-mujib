import java.util.Random;

public class Deck {
    Card[] cardArray = new Card[52];
    private int nextCardIndex = 0;

    Deck() { // constructor
        int suits = 4;
        int cardType = 13;
        int cardCount = 0;
        for (int i = 1; i <= suits; i++) {
            for (int j = 1; j <= cardType; j++) {
                cardArray[cardCount] = new Card(i, j);
                cardCount++;
            }
        }
    }

    public void print() {
        for (int i = 0; i < cardArray.length; i++) {
            System.out.println(cardArray[i]);
        }
    }

    // 7a. Method untuk mengacak deck
    public void shuffle() {
        Random rand = new Random();
        for (int i = 0; i < cardArray.length; i++) {
            int swapIndex = rand.nextInt(cardArray.length);
            Card temp = cardArray[i];
            cardArray[i] = cardArray[swapIndex];
            cardArray[swapIndex] = temp;
        }
        nextCardIndex = 0;
    }

    // Mengambil 1 kartu teratas dari deck
    public Card deal() {
        if (nextCardIndex < cardArray.length) {
            Card dealtCard = cardArray[nextCardIndex];
            nextCardIndex++;
            return dealtCard;
        }
        return null;
    }
}