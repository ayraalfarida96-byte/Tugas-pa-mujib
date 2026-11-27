public class Fish {
    // 1. Instance variable
    String typeOfFish;
    int friendliness;

    // 2. Constructor tanpa argument
    public Fish() {
        typeOfFish = "Unknown";
        friendliness = 3;
    }

    // 3. Constructor dengan parameter (String t, int f)
    public Fish(String t, int f) {
        typeOfFish = t;
        friendliness = f;
    }

    // 5. Method untuk mengembalikan tingkat keramahan ikan
    public int getFriendliness() {
        return friendliness;
    }

    public String getTypeOfFish() {
        return typeOfFish;
    }

    // 7. Method nicestFish dengan 2 parameter Fish
    public static Fish nicestFish(Fish fish1, Fish fish2) {
        if (fish1.getFriendliness() >= fish2.getFriendliness()) {
            return fish1;
        } else {
            return fish2;
        }
    }

    // 8. Modifikasi nicestFish menjadi variable argument method (varargs)
    public static Fish nicestFish(Fish... fishes) {
        if (fishes.length == 0) {
            return null;
        }
        Fish temp = fishes[0];
        for (int i = 1; i < fishes.length; i++) {
            if (fishes[i].getFriendliness() > temp.getFriendliness()) {
                temp = fishes[i];
            }
        }
        return temp;
    }

    @Override
    public String toString() {
        return typeOfFish + " (Tingkat Keramahan: " + friendliness + ")";
    }
}