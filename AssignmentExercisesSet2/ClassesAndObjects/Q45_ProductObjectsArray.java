class ProductQ45 {
    public String name;
    public double price;

    public void display() {
        System.out.println(name + " - " + price);
    }
}

public class Q45_ProductObjectsArray {
    public static void main(String[] args) {
        ProductQ45[] products = new ProductQ45[3];

        products[0] = new ProductQ45();
        products[0].name = "Notebook";
        products[0].price = 2.50;

        products[1] = new ProductQ45();
        products[1].name = "Pen";
        products[1].price = 1.25;

        products[2] = new ProductQ45();
        products[2].name = "Bag";
        products[2].price = 18.00;

        for (ProductQ45 product : products) {
            product.display();
        }
    }
}
