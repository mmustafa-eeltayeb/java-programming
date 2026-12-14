class RectangleQ42 {
    public double length;
    public double width;

    public double calculateArea() {
        return length * width;
    }
}

public class Q42_RectangleArea {
    public static void main(String[] args) {
        RectangleQ42 rectangle = new RectangleQ42();
        rectangle.length = 8.0;
        rectangle.width = 5.0;

        System.out.println("Area = " + rectangle.calculateArea());
    }
}
