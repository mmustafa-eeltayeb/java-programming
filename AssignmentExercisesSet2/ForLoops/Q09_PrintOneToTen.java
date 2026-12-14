public class Q09_PrintOneToTen {
    public static void main(String[] args) {
        for (int i = 1; i <= 10; i++) {
            System.out.print(i + (i < 10 ? " " : ""));
        }
        System.out.println();
    }
}
