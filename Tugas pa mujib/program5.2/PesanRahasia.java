import java.util.Scanner;

public class PesanRahasia {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        String pesan = "";
        int jumlahKode = 10;

        System.out.println("Masukkan 10 angka kode rahasia (1-7) satu per satu:");

        for (int i = 1; i <= jumlahKode; i++) {
            int kode;
            String huruf = "";
            boolean valid;

            do {
                valid = true;
                System.out.print("Angka ke-" + i + ": ");
                kode = input.nextInt();

                switch (kode) {
                    case 1:
                        huruf = "D";
                        break;
                    case 2:
                        huruf = "W";
                        break;
                    case 3:
                        huruf = "E";
                        break;
                    case 4:
                        huruf = "L";
                        break;
                    case 5:
                        huruf = "H";
                        break;
                    case 6:
                        huruf = "O";
                        break;
                    case 7:
                        huruf = "R";
                        break;
                    default:
                        valid = false;
                        System.out.println("Angka " + kode + " belum terpecahkan. Silakan masukkan angka baru (1-7).");
                }
            } while (!valid);

            pesan += huruf;
        }

        System.out.println("\nPesan yang terurai: " + pesan);
        input.close();
    }
}