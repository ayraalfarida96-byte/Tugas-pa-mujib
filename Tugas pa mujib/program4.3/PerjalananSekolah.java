import java.util.Scanner;

public class PerjalananSekolah {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        final int KAPASITAS_BUS = 45;

        System.out.print("Masukkan jumlah orang yang mendaftar: ");
        int jumlahOrang = input.nextInt();

        int jumlahBus = jumlahOrang / KAPASITAS_BUS;
        int orangVan = jumlahOrang % KAPASITAS_BUS;

        System.out.println("Jumlah bus yang diperlukan: " + jumlahBus);
        System.out.println("Jumlah orang yang naik van: " + orangVan);

        input.close();
    }
}