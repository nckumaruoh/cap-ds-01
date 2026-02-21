package capds01.service;

import capds01.ds.hash.HashTableChaining;
import capds01.ds.queue.LinkedQueue;
import capds01.model.Order;
import capds01.model.Product;

public class OrderService {
    private final InventoryService inv;
    private final UndoService undo;

    private final LinkedQueue<Order> q = new LinkedQueue<>();
    private final HashTableChaining<String, Order> orderIndex = new HashTableChaining<>(101);

    public OrderService(InventoryService inv, UndoService undo) {
        this.inv = inv;
        this.undo = undo;
    }
    public int pendingCount() {
    return q.size();
}

    public void placeOrder(Order o) {
        orderIndex.put(o.orderId, o);
        q.enqueue(o);
    }

    public Order getOrder(String orderId) {
        return orderIndex.get(orderId);
    }

    public void processNext() {
        Order o = q.dequeue();
        if (o == null) {
            System.out.println("No pending orders.");
            return;
        }

        final boolean[] ok = {true};

        // Check availability
        o.items.forEach(it -> {
            Product p = inv.findBySku(it.sku);
            if (p == null || p.stock < it.qty) ok[0] = false;
        });

        if (!ok[0]) {
            o.status = "REJECTED";
            System.out.println("Order " + o.orderId + " rejected (insufficient stock).");
            return;
        }

        // Deduct stock + record undo actions
        o.items.forEach(it -> {
            inv.adjustStock(it.sku, -it.qty);
            undo.record(() -> inv.adjustStock(it.sku, +it.qty));
        });

        o.status = "PROCESSED";
        System.out.println("Order " + o.orderId + " processed. Total = ₹" + o.total());
    }
}