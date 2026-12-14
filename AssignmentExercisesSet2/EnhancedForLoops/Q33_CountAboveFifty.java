public class Q33_CountAboveFifty {
    public static void main(String[] args) {
        int[] numbers = {45, 60, 72, 50, 91, 30};
        int count = 0;

        for (int number : numbers) {
            if (number > 50) {
                count++;
            }
        }

        System.out.println("Values greater than 50 = " + count);
    }
}
