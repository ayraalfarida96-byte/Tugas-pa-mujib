import java.util.Scanner;

public class CatRuangan {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        final int LUAS_5L = 1500;
        final int HARGA_5L = 15;
        final int LUAS_1L = 300;
        final int HARGA_1L = 4;

        System.out.print("Masukkan tinggi ruangan (kaki): ");
        double tinggi = input.nextDouble();

        System.out.print("Masukkan panjang ruangan (kaki): ");
        double panjang = input.nextDouble();

        System.out.print("Masukkan lebar ruangan (kaki): ");
        double lebar = input.nextDouble();

        // Dinding (4 sisi) + langit-langit (tanpa lantai)
        double luasDinding = 2 * (panjang * tinggi) + 2 * (lebar * tinggi);
        double luasLangitLangit = panjang * lebar;
        double totalLuas = luasDinding + luasLangitLangit;

        // Sisa luas setelah memakai ember 5L sebanyak mungkin
        int kaleng5L = (int) Math.floor(totalLuas / LUAS_5L);
        double sisaLuas = totalLuas - (kaleng5L * LUAS_5L);

        int kaleng1L = 0;
        if (sisaLuas > 0) {
            kaleng1L = (int) Math.ceil(sisaLuas / LUAS_1L);
            // Jika sisa luas lebih hemat ditutup dengan menambah 1 kaleng 5L (misalnya sisa > 3 kaleng 1L -> > 900 kaki persegi)
            if (kaleng1L * HARGA_1L > HARGA_5L) {
                kaleng5L += 1;
                kaleng1L = 0;
            }
        }

        int totalLiter = (kaleng5L * 5) + (kaleng1L * 1);
        int totalBiaya = (kaleng5L * HARGA_5L) + (kaleng1L * HARGA_1L);

        System.out.println("Total luas yang dicat: " + totalLuas + " kaki persegi");
        System.out.println("Total liter cat dibutuhkan: " + totalLiter + " liter");
        System.out.println("Jumlah kaleng 5 liter: " + kaleng5L);
        System.out.println("Jumlah kaleng 1 liter: " + kaleng1L);
        System.out.println("Total biaya: $" + totalBiaya);

        input.close();
    }
}