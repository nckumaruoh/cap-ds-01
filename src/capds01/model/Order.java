package capds01.model;

import capds01.ds.list.SinglyLinkedList;

public class Order {
    public final String orderId;
    public final String customerId;
    public final SinglyLinkedList<OrderItem> items = new SinglyLinkedList<>();
    public String status = "PLACED";

    public Order(String orderId, String customerId) {
        this.orderId = orderId;
        this.customerId = customerId;
    }

    public void addItem(OrderItem it) {
        items.addLast(it);
    }

    public double total() {
        final double[] sum = {0.0};
        items.forEach(x -> sum[0] += x.cost());
        return sum[0];
    }
}