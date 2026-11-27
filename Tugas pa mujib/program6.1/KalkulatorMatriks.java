import java.util.Scanner;

public class KalkulatorMatriks {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Pilih ukuran matriks (2 untuk 2x2, 3 untuk 3x3): ");
        int ukuran = input.nextInt();
        while (ukuran != 2 && ukuran != 3) {
            System.out.print("Ukuran tidak valid. Masukkan 2 atau 3: ");
            ukuran = input.nextInt();
        }

        int[][] matriksA = new int[ukuran][ukuran];
        int[][] matriksB = new int[ukuran][ukuran];
        boolean adaA = false;
        boolean adaB = false;
        char pilihan;

        do {
            System.out.println("\n=== MENU MATRIKS (" + ukuran + "x" + ukuran + ") ===");
            System.out.println("a. Masukkan Matriks A");
            System.out.println("b. Masukkan Matriks B");
            System.out.println("c. Tampilkan A + B");
            System.out.println("d. Tampilkan A - B");
            System.out.println("e. Tampilkan A * B");
            System.out.println("f. Keluar");
            System.out.print("Pilih opsi (a-f): ");
            pilihan = input.next().toLowerCase().charAt(0);

            switch (pilihan) {
                case 'a':
                    System.out.println("Masukkan elemen Matriks A:");
                    isiMatriks(input, matriksA);
                    adaA = true;
                    break;
                case 'b':
                    System.out.println("Masukkan elemen Matriks B:");
                    isiMatriks(input, matriksB);
                    adaB = true;
                    break;
                case 'c':
                    if (adaA && adaB) {
                        System.out.println("Hasil A + B:");
                        tampilkanMatriks(tambahMatriks(matriksA, matriksB));
                    } else {
                        System.out.println("Harap masukkan Matriks A dan Matriks B terlebih dahulu.");
                    }
                    break;
                case 'd':
                    if (adaA && adaB) {
                        System.out.println("Hasil A - B:");
                        tampilkanMatriks(kurangMatriks(matriksA, matriksB));
                    } else {
                        System.out.println("Harap masukkan Matriks A dan Matriks B terlebih dahulu.");
                    }
                    break;
                case 'e':
                    if (adaA && adaB) {
                        System.out.println("Hasil A * B:");
                        tampilkanMatriks(kaliMatriks(matriksA, matriksB));
                    } else {
                        System.out.println("Harap masukkan Matriks A dan Matriks B terlebih dahulu.");
                    }
                    break;
                case 'f':
                    System.out.println("Program selesai.");
                    break;
                default:
                    System.out.println("Opsi tidak valid. Silakan pilih a sampai f.");
            }
        } while (pilihan != 'f');

        input.close();
    }

    public static void isiMatriks(Scanner input, int[][] matriks) {
        for (int i = 0; i < matriks.length; i++) {
            for (int j = 0; j < matriks[i].length; j++) {
                System.out.print("Elemen [" + i + "][" + j + "]: ");
                matriks[i][j] = input.nextInt();
            }
        }
    }

    public static int[][] tambahMatriks(int[][] a, int[][] b) {
        int n = a.length;
        int[][] hasil = new int[n][n];
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                hasil[i][j] = a[i][j] + b[i][j];
            }
        }
        return hasil;
    }

    public static int[][] kurangMatriks(int[][] a, int[][] b) {
        int n = a.length;
        int[][] hasil = new int[n][n];
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                hasil[i][j] = a[i][j] - b[i][j];
            }
        }
        return hasil;
    }

    public static int[][] kaliMatriks(int[][] a, int[][] b) {
        int n = a.length;
        int[][] hasil = new int[n][n];
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                int jumlah = 0;
                for (int k = 0; k < n; k++) {
                    jumlah += a[i][k] * b[k][j];
                }
                hasil[i][j] = jumlah;
            }
        }
        return hasil;
    }

    public static void tampilkanMatriks(int[][] matriks) {
        for (int i = 0; i < matriks.length; i++) {
            System.out.print("[ ");
            for (int j = 0; j < matriks[i].length; j++) {
                System.out.print(matriks[i][j] + " ");
            }
            System.out.println("]");
        }
    }
}