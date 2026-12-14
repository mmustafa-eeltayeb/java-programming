import java.util.Scanner;

public class Q23_PasswordChecker {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        String password = "";

        while (!password.equals("Java123")) {
            System.out.print("Enter the password: ");
            password = input.nextLine();

            if (!password.equals("Java123")) {
                System.out.println("Incorrect password. Try again.");
            }
        }

        System.out.println("Access granted.");
        input.close();
    }
}
