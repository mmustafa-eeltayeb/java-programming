import java.util.Scanner;

public class Q22_SumUntilZero {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int sum = 0;
        int number;

        System.out.println("Enter integers (0 to stop):");
        number = Integer.parseInt(input.nextLine());

        while (number != 0) {
            sum += number;
            number = Integer.parseInt(input.nextLine());
        }

        System.out.println("Sum = " + sum);
        input.close();
    }
}
