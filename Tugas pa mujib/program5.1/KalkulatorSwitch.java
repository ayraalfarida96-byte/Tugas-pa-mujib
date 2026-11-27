import java.util.Scanner;

public class KalkulatorSwitch {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Masukkan angka pertama (double): ");
        double angka1 = input.nextDouble();

        System.out.print("Masukkan angka kedua (double): ");
        double angka2 = input.nextDouble();

        System.out.print("Masukkan operator (*, +, /, %, -): ");
        char operator = input.next().charAt(0);

        switch (operator) {
            case '+':
                System.out.println("Hasil: " + (angka1 + angka2));
                break;
            case '-':
                System.out.println("Hasil: " + (angka1 - angka2));
                break;
            case '*':
                System.out.println("Hasil: " + (angka1 * angka2));
                break;
            case '/':
                if (angka2 != 0) {
                    System.out.println("Hasil: " + (angka1 / angka2));
                } else {
                    System.out.println("Error: Pembagian dengan nol tidak diperbolehkan.");
                }
                break;
            case '%':
                if (angka2 != 0) {
                    System.out.println("Hasil: " + (angka1 % angka2));
                } else {
                    System.out.println("Error: Modulus dengan nol tidak diperbolehkan.");
                }
                break;
            default:
                System.out.println("Operator tidak valid.");
        }

        input.close();
    }
}