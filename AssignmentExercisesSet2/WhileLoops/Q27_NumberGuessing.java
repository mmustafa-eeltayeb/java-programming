import java.util.Scanner;

public class Q27_NumberGuessing {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int secretNumber = 7;
        int guess = 0;

        while (guess != secretNumber) {
            System.out.print("Guess the secret number: ");
            guess = Integer.parseInt(input.nextLine());

            if (guess > secretNumber) {
                System.out.println("Too high.");
            } else if (guess < secretNumber) {
                System.out.println("Too low.");
            }
        }

        System.out.println("Correct! You guessed the number.");
        input.close();
    }
}
