package capds01.model;

public class OrderItem {
    public final String sku;
    public final int qty;
    public final double unitPrice;

    public OrderItem(String sku, int qty, double unitPrice) {
        this.sku = sku;
        this.qty = qty;
        this.unitPrice = unitPrice;
    }

    public double cost() { return qty * unitPrice; }

    @Override
    public String toString() {
        return sku + " x" + qty + " @₹" + unitPrice + " = ₹" + cost();
    }
}