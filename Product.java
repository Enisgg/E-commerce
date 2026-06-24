public class Product {
    String name;
    double price;
    String imagePath;

    public Product(String name, double price, String imagePath) {
        this.name = name;
        this.price = price;
        this.imagePath = imagePath;
    }

    @Override
    public String toString() {
        return name + " - $" + price;
    }
}


