public class Hand {
    Card[] cards = new Card[5];
    int cardCount = 0;

    public void addCard(Card c) {
        if (cardCount < cards.length && c != null) {
            cards[cardCount] = c;
            cardCount++;
        }
    }

    // 7c. Ace bernilai 11 di awal; jika total > 21, Ace diubah menjadi 1
    public int getTotalPoints() {
        int total = 0;
        int aceCount = 0;

        for (int i = 0; i < cardCount; i++) {
            total += cards[i].points;
            if (cards[i].name.equals("Ace")) {
                aceCount++;
            }
        }

        while (total > 21 && aceCount > 0) {
            total -= 10; // Mengubah nilai Ace dari 11 menjadi 1
            aceCount--;
        }

        return total;
    }

    public void showHand(String owner) {
        System.out.println("\nKartu " + owner + ":");
        for (int i = 0; i < cardCount; i++) {
            System.out.println("- " + cards[i]);
        }
        System.out.println("Total poin " + owner + ": " + getTotalPoints());
    }
}