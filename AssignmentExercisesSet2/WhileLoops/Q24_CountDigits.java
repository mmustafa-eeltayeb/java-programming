import java.util.Scanner;

public class Q24_CountDigits {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Enter a positive integer: ");
        int number = Integer.parseInt(input.nextLine());

        if (number <= 0) {
            System.out.println("Please enter a positive integer.");
        } else {
            int count = 0;
            while (number > 0) {
                count++;
                number /= 10;
            }
            System.out.println("Number of digits = " + count);
        }

        input.close();
    }
}
