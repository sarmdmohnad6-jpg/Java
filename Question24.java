import java.util.Scanner;

public class Question24 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Enter a positive integer: ");
        int number = input.nextInt();

        while (number <= 0) {
            System.out.print("Invalid. Enter a positive integer: ");
            number = input.nextInt();
        }

        int remaining = number;
        int digits = 0;

        while (remaining > 0) {
            remaining /= 10;
            digits++;
        }

        System.out.println(number + " has " + digits + " digits.");
        input.close();
    }
}
