import java.util.Scanner;

public class SeleksiMountville {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Apakah Anda valedictorian atau salutatorian? (ya/tidak): ");
        String posisi = input.next().trim().toLowerCase();

        System.out.print("Masukkan jumlah siswa di sekolah Anda: ");
        int jumlahSiswa = input.nextInt();

        System.out.print("Masukkan GPA Anda (contoh 3.5): ");
        double gpa = input.nextDouble();

        System.out.print("Masukkan skor SAT Anda: ");
        int sat = input.nextInt();

        boolean peringkatTop = (posisi.equals("ya") || posisi.equals("true")) && jumlahSiswa >= 1400;
        boolean jalur1 = gpa >= 4.0 && sat >= 1100;
        boolean jalur2 = gpa >= 3.5 && sat >= 1300;
        boolean jalur3 = gpa >= 3.0 && sat >= 1500;

        if (peringkatTop || jalur1 || jalur2 || jalur3) {
            System.out.println("Selamat! Anda diterima di Mountville University.");
        } else {
            System.out.println("Maaf, Anda belum memenuhi syarat penerimaan Mountville University.");
        }

        input.close();
    }
}