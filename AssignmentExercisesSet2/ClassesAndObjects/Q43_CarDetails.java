class CarQ43 {
    public String brand;
    public String model;
    public int year;

    public void displayDetails() {
        System.out.println("Brand: " + brand);
        System.out.println("Model: " + model);
        System.out.println("Year: " + year);
        System.out.println();
    }
}

public class Q43_CarDetails {
    public static void main(String[] args) {
        CarQ43 firstCar = new CarQ43();
        firstCar.brand = "Toyota";
        firstCar.model = "Corolla";
        firstCar.year = 2020;

        CarQ43 secondCar = new CarQ43();
        secondCar.brand = "Honda";
        secondCar.model = "Civic";
        secondCar.year = 2022;

        firstCar.displayDetails();
        secondCar.displayDetails();
    }
}
