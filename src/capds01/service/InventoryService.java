package capds01.service;

import capds01.ds.hash.HashTableChaining;
import capds01.model.Product;
import capds01.ds.list.SinglyLinkedList;

public class InventoryService {
    private final HashTableChaining<String, Product> skuIndex;
    private final SinglyLinkedList<Product> products = new SinglyLinkedList<>();

    public InventoryService(int cap) {
        this.skuIndex = new HashTableChaining<>(cap);
    }

    public void addProduct(Product p) {
        skuIndex.put(p.sku, p);
         
        products.addLast(p);
    }

    public Product findBySku(String sku) {
        return skuIndex.get(sku);
    }

    public boolean adjustStock(String sku, int delta) {
        Product p = skuIndex.get(sku);
        if (p == null) return false;
        int ns = p.stock + delta;
        if (ns < 0) return false;
        p.stock = ns;
        return true;
    }
    public Product[] allProductsArray() {
    Object[] a = products.toArray();
    Product[] out = new Product[a.length];
    for (int i = 0; i < a.length; i++) out[i] = (Product) a[i];
    return out;
}
}