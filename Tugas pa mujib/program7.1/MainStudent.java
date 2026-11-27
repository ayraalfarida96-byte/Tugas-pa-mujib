public class MainStudent {
    public static void main(String[] args) {
        // 5. Tiga instance berdasarkan tabel
        Student m1 = new Student("Mary Jones", 14, 46);
        Student m2 = new Student("John Stiner", 60, 173);
        Student m3 = new Student("Ari Samala", 31, 69);

        System.out.println("=== Data Awal Mahasiswa ===");
        m1.tampilkanInfo();
        m2.tampilkanInfo();
        m3.tampilkanInfo();

        // 6. Tambahkan 13 kredit dan 52 poin mutu ke Ari Samala
        m3.tambahKreditDanPoin(13, 52);

        System.out.println("\n=== Data Ari Samala Setelah Update ===");
        m3.tampilkanInfo();
    }
}