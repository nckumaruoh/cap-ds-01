package capds01.model;

public class Product {
    public final String sku;
    public final String name;
    public final double price;
    public int stock;

    public Product(String sku, String name, double price, int stock) {
        this.sku = sku;
        this.name = name;
        this.price = price;
        this.stock = stock;
    }

    @Override
    public String toString() {
        return sku + " | " + name + " | ₹" + price + " | stock=" + stock;
    }
}