import java.util.Scanner;

public class Question27 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int secret = 42;
        int guess;

        System.out.print("Guess the secret number: ");
        guess = input.nextInt();

        while (guess != secret) {
            if (guess > secret) {
                System.out.println("Too high!");
            } else {
                System.out.println("Too low!");
            }
            System.out.print("Try again: ");
            guess = input.nextInt();
        }

        System.out.println("Correct! You guessed it.");
        input.close();
    }
}
