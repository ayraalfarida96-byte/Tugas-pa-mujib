import java.util.Arrays;
import java.util.Scanner;

public class CekAnagram {
    public static String bersihkanTeks(String teks) {
        // Mengubah ke huruf kecil dan menghapus selain huruf/angka (mengabaikan spasi & tanda baca)
        return teks.toLowerCase().replaceAll("[^a-z0-9]", "");
    }

    public static boolean adalahAnagram(String teks1, String teks2) {
        String bersih1 = bersihkanTeks(teks1);
        String bersih2 = bersihkanTeks(teks2);

        if (bersih1.length() != bersih2.length()) {
            return false;
        }

        char[] arr1 = bersih1.toCharArray();
        char[] arr2 = bersih2.toCharArray();

        Arrays.sort(arr1);
        Arrays.sort(arr2);

        return Arrays.equals(arr1, arr2);
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Masukkan teks pertama: ");
        String teks1 = input.nextLine();

        System.out.print("Masukkan teks kedua: ");
        String teks2 = input.nextLine();

        if (adalahAnagram(teks1, teks2)) {
            System.out.println("Hasil: Merupakan ANAGRAM.");
        } else {
            System.out.println("Hasil: BUKAN anagram.");
        }

        input.close();
    }
}