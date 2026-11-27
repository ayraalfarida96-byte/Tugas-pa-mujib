public class TestMusicStore {
    public static void main(String[] args) {
        Guitar gitar1 = new Guitar(2000000, 5, true, 6, true);

        System.out.println("Gitar Elektrik : " + gitar1.getIsElectric());
        System.out.println("Jumlah Senar   : " + gitar1.getNumStrings());
        System.out.println("Stok Tersedia  : " + gitar1.getNumInStock());
        System.out.printf("Harga Jual (On Sale -15%%)     : Rp %.0f%n", gitar1.getPrice());
        System.out.printf("Harga Karyawan (Diskon -25%%)  : Rp %.0f%n", gitar1.applyEmployeeDiscount());
    }
}