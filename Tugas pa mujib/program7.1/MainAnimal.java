public class MainAnimal {
    public static void main(String[] args) {
        Animal animal1 = new Animal();
        Animal animal2 = new Animal(120, 5, 18);

        System.out.println("Animal #1 memiliki kecepatan " + animal1.getSpeed() + " mph");
        System.out.println("Animal #2 memiliki kecepatan " + animal2.getSpeed() + " mph");
    }
}