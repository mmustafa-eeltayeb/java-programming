public class Q31_SumArray {
    public static void main(String[] args) {
        int[] numbers = {5, 10, 15, 20};
        int sum = 0;

        for (int number : numbers) {
            sum += number;
        }

        System.out.println("Sum = " + sum);
    }
}
