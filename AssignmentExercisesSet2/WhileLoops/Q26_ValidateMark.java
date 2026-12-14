import java.util.Scanner;

public class Q26_ValidateMark {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int mark;

        do {
            System.out.print("Enter a mark from 0 to 100: ");
            mark = Integer.parseInt(input.nextLine());

            if (mark < 0 || mark > 100) {
                System.out.println("Invalid mark. Try again.");
            }
        } while (mark < 0 || mark > 100);

        System.out.println("Valid mark = " + mark);
        input.close();
    }
}
