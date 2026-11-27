import java.util.Scanner;

public class Main {
    public static Card ambilKartuAcak() {
        int suitNumber = (int) (Math.random() * 4.0 + 1);
        int faceNumber = (int) (Math.random() * 13.0 + 1);
        return new Card(suitNumber, faceNumber);
    }

    public static int hitungTotalPoin(Card[] hand, int jumlahKartu) {
        int total = 0;
        for (int i = 0; i < jumlahKartu; i++) {
            total += hand[i].points;
        }
        return total;
    }

    public static void tampilkanHand(Card[] hand, int jumlahKartu) {
        System.out.println("Kartu di tangan (" + jumlahKartu + " kartu):");
        for (int i = 0; i < jumlahKartu; i++) {
            System.out.println("- " + hand[i]);
        }
        System.out.println("Total poin saat ini: " + hitungTotalPoin(hand, jumlahKartu));
    }

    public static void main(String args[]) {
        Scanner input = new Scanner(System.in);
        Card[] hand = new Card[5];
        int jumlahKartu = 0;

        // 7. Dua kartu acak awal
        hand[jumlahKartu++] = ambilKartuAcak();
        hand[jumlahKartu++] = ambilKartuAcak();

        // 8a. Tampilkan total nilai poin untuk dua kartu acak tersebut
        tampilkanHand(hand, jumlahKartu);

        // 8b & 8c. Loop sampai poin > 21, berhenti, atau total kartu mencapai 5
        while (jumlahKartu < 5 && hitungTotalPoin(hand, jumlahKartu) <= 21) {
            System.out.print("\nApakah Anda ingin kartu lagi? (y/t): ");
            char jawab = input.next().toLowerCase().charAt(0);
            if (jawab == 'y') {
                Card kartuBaru = ambilKartuAcak();
                hand[jumlahKartu++] = kartuBaru;
                System.out.println("Kartu baru: " + kartuBaru);
                tampilkanHand(hand, jumlahKartu);
            } else {
                break;
            }
        }

        if (hitungTotalPoin(hand, jumlahKartu) > 21) {
            System.out.println("Total poin melebihi 21!");
        } else if (jumlahKartu == 5) {
            System.out.println("Anda sudah mencapai batas maksimal 5 kartu.");
        }

        input.close();
    }
}