public class TestShape {
    public static void main(String[] args) {
        Shape s1 = new Shape();
        Shape s2 = new Shape(4, true);

        System.out.println("s1 awal: " + s1);
        s1.setNumSides(6);
        s1.setRegular(true);
        System.out.println("s1 setelah diubah: " + s1.getNumSides() + " sisi, beraturan = " + s1.isRegular());

        System.out.println("s2: " + s2);
    }
}