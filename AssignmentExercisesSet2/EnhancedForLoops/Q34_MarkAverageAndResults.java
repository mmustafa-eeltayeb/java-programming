public class Q34_MarkAverageAndResults {
    public static void main(String[] args) {
        int[] marks = {75, 42, 88, 50, 36};
        int total = 0;

        for (int mark : marks) {
            total += mark;
        }

        double average = (double) total / marks.length;
        System.out.println("Average = " + average);

        for (int mark : marks) {
            if (mark >= 50) {
                System.out.println(mark + ": Pass");
            } else {
                System.out.println(mark + ": Fail");
            }
        }
    }
}
