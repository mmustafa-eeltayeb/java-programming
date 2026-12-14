import java.util.Scanner;

public class Q21_Countdown {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Enter a positive number: ");
        int number = Integer.parseInt(input.nextLine());

        if (number <= 0) {
            System.out.println("Please enter a positive number.");
        } else {
            while (number >= 0) {
                System.out.println(number);
                number--;
            }
        }

        input.close();
    }
}
