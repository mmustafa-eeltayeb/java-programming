class CircleQ49 {
    private double radius;

    public CircleQ49(double radius) {
        setRadius(radius);
    }

    public double getRadius() {
        return radius;
    }

    public void setRadius(double radius) {
        if (radius >= 0) {
            this.radius = radius;
        } else {
            System.out.println("Radius cannot be negative.");
        }
    }

    public double calculateArea() {
        return Math.PI * radius * radius;
    }
}

public class Q49_Circle {
    public static void main(String[] args) {
        CircleQ49 firstCircle = new CircleQ49(5.0);
        CircleQ49 secondCircle = new CircleQ49(3.0);

        System.out.println("First radius: " + firstCircle.getRadius());
        System.out.println("First area: " + firstCircle.calculateArea());
        System.out.println("Second radius: " + secondCircle.getRadius());
        System.out.println("Second area: " + secondCircle.calculateArea());
    }
}
