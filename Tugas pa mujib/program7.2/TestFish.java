public class TestFish {
    public static void main(String[] args) {
        // 6. Inisialisasi 2 ikan baru: Amber dan James
        Fish amber = new Fish("AngelFish", 5);
        Fish james = new Fish("Guppy", 3);

        // 7. Uji nicestFish dengan 2 ikan (Amber dan James)
        Fish palingRamah2 = Fish.nicestFish(amber, james);
        System.out.println("Hasil uji 2 ikan (No. 7): " + palingRamah2);

        // 8 & 9. Uji nicestFish versi variable argument dengan Amber dan James (serta ikan tambahan opsional)
        Fish palingRamahVarargs = Fish.nicestFish(amber, james);
        System.out.println("Hasil uji varargs Amber & James (No. 9): " + palingRamahVarargs);

        if (palingRamahVarargs == amber) {
            System.out.println("Ikan yang dikembalikan adalah: Amber (AngelFish)");
        } else {
            System.out.println("Ikan yang dikembalikan adalah: James (Guppy)");
        }
    }
}