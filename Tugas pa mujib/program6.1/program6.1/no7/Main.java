import java.util.Scanner;

public class Main {
    public static void main(String args[]) {
        Scanner input = new Scanner(System.in);

        Deck d = new Deck();
        // 7a. Acak deck dan verifikasi urutannya
        d.shuffle();
        System.out.println("=== Verifikasi Deck Setelah Diacak (5 Kartu Teratas) ===");
        for (int i = 0; i < 5; i++) {
            System.out.println(d.cardArray[i]);
        }
        // Reset ulang acakan untuk permainan
        d.shuffle();

        // 7b & 7d. Hand Pemain dan Hand Dealer
        Hand playerHand = new Hand();
        Hand dealerHand = new Hand();

        // Distribusikan 2 kartu awal untuk pemain dan dealer
        playerHand.addCard(d.deal());
        playerHand.addCard(d.deal());

        dealerHand.addCard(d.deal());
        dealerHand.addCard(d.deal());

        System.out.println("\n=== PERMAINAN DIMULAI ===");
        playerHand.showHand("Pemain");

        // Giliran Pemain (maksimal 5 kartu atau poin > 21)
        while (playerHand.cardCount < 5 && playerHand.getTotalPoints() <= 21) {
            System.out.print("\nApakah Anda ingin mengambil kartu lagi? (y/t): ");
            char jawab = input.next().toLowerCase().charAt(0);
            if (jawab == 'y') {
                playerHand.addCard(d.deal());
                playerHand.showHand("Pemain");
            } else {
                break;
            }
        }

        int playerPoints = playerHand.getTotalPoints();
        if (playerPoints > 21) {
            System.out.println("\nPoin Anda melebihi 21 (Bust)! Dealer menang.");
        } else {
            // 7d. Giliran Dealer: berhenti mengambil kartu jika poin >= 16 atau kartu sudah 5
            while (dealerHand.getTotalPoints() < 16 && dealerHand.cardCount < 5) {
                dealerHand.addCard(d.deal());
            }

            dealerHand.showHand("Dealer");
            int dealerPoints = dealerHand.getTotalPoints();

            System.out.println("\n=== HASIL AKHIR ===");
            if (dealerPoints > 21) {
                System.out.println("Poin Dealer melebihi 21! Anda menang!");
            } else if (playerPoints > dealerPoints) {
                System.out.println("Selamat! Poin Anda (" + playerPoints + ") lebih tinggi dari Dealer (" + dealerPoints + "). Anda menang!");
            } else if (playerPoints < dealerPoints) {
                System.out.println("Dealer menang dengan poin " + dealerPoints + " melawan " + playerPoints + ".");
            } else {
                System.out.println("Seri (Tie)! Sama-sama memiliki poin " + playerPoints + ".");
            }
        }

        input.close();
    }
}