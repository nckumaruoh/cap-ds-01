package capds01.runner;

import capds01.ds.algo.Search;
import capds01.ds.algo.Sort;
import capds01.model.Order;
import capds01.model.OrderItem;
import capds01.model.Product;
import capds01.service.InventoryService;
import capds01.service.OrderService;
import capds01.service.UndoService;
import java.util.Scanner;


import java.util.Comparator;

public class ScenarioRunner {
    private final InventoryService inv = new InventoryService(97);
    private final UndoService undo = new UndoService();
    private final OrderService orders = new OrderService(inv, undo);

    private boolean productsLoaded = false;
    private boolean ordersPlaced = false;
    private Order currentOrder = null;

    // ---------------- Scenario actions ----------------
    public void scenario1_loadProducts() {
        if (productsLoaded) {
    System.out.println("Scenario1: Products already loaded.");
    return;
}
        inv.addProduct(new Product("SKU101", "Mouse", 499, 10));
        inv.addProduct(new Product("SKU102", "Keyboard", 999, 8));
        inv.addProduct(new Product("SKU103", "USB-C Cable", 199, 25));
        inv.addProduct(new Product("SKU104", "Laptop Stand", 799, 5));
        productsLoaded = true;
        System.out.println("Scenario1: Products loaded.");
    }
    public void processAllPendingOrders() {
    ensureOrders();
    int n = orders.pendingCount();
    if (n == 0) {
        System.out.println("No pending orders.");
        return;
    }
    System.out.println("Processing " + n + " order(s)...");
    while (orders.pendingCount() > 0) {
        orders.processNext();
    }
}
   public void scenario2_placeOrders() {
    ensureProducts();

    Product p101 = mustGet("SKU101");
    Product p102 = mustGet("SKU102");
    Product p103 = mustGet("SKU103");
    Product p104 = mustGet("SKU104");

    if (p101 == null || p102 == null || p103 == null || p104 == null) {
        System.out.println("Cannot place default orders because required products are missing.");
        return;
    }

    Order o1 = new Order("ORD001", "CUST01");
    o1.addItem(new OrderItem("SKU101", 2, p101.price));
    o1.addItem(new OrderItem("SKU103", 3, p103.price));

    Order o2 = new Order("ORD002", "CUST02");
    o2.addItem(new OrderItem("SKU104", 2, p104.price));
    o2.addItem(new OrderItem("SKU102", 1, p102.price));

    orders.placeOrder(o1);
    orders.placeOrder(o2);
    ordersPlaced = true;

    System.out.println("Scenario2: Orders placed into processing queue.");
}

    public void processNextOrderOnly() {
        ensureOrders();
        orders.processNext();
    }
    public void timingDemoSorts(Scanner sc) {
    ensureProducts();
    System.out.print("Enter N for timing demo (e.g., 1000 or 5000): ");
    int n = Integer.parseInt(sc.nextLine().trim());

    Product[] small = inv.allProductsArray();
    if (small.length == 0) {
        System.out.println("No products available.");
        return;
    }

    java.util.Random rnd = new java.util.Random(7);
    Product[] base = new Product[n];
    for (int i = 0; i < n; i++) base[i] = small[rnd.nextInt(small.length)];

    Product[] a1 = java.util.Arrays.copyOf(base, base.length);
    Product[] a2 = java.util.Arrays.copyOf(base, base.length);

    Comparator<Product> byPrice = (x, y) -> Double.compare(x.price, y.price);

    long t1 = System.nanoTime();
    Sort.insertion(a1, byPrice);
    long t2 = System.nanoTime();
    Sort.mergeSort(a2, byPrice);
    long t3 = System.nanoTime();

    System.out.println("Insertion sort time (ms): " + (t2 - t1) / 1_000_000.0);
    System.out.println("Merge sort time (ms):     " + (t3 - t2) / 1_000_000.0);
}

public void printCOMapping() {
    System.out.println("CO Mapping:");
    System.out.println("CO1: Sort/Search in ds/algo (Sort.mergeSort, Sort.insertion, Search.binary)");
    System.out.println("CO2: SinglyLinkedList used for Order.items and Inventory catalog");
    System.out.println("CO3: LinkedQueue for orders + ArrayStack for undo");
    System.out.println("CO4: HashTableChaining for SKU->Product and OrderID->Order");
}

    public void undoLastOnly() {
        boolean ok = undo.undoLast();
        System.out.println("Undo last action: " + (ok ? "DONE" : "NOTHING TO UNDO"));
    }
    private Product mustGet(String sku) {
    Product p = inv.findBySku(sku);
    if (p == null) {
        System.out.println("NOTE: Missing " + sku + ". Loading default products now...");
        scenario1_loadProducts();
        p = inv.findBySku(sku);
    }
    return p;
}

   
    public void scenario4_sortReport() {
        ensureProducts();

        Product[] arr = productsArray();
        Comparator<Product> byStock = (a, b) -> Integer.compare(a.stock, b.stock);
        Sort.mergeSort(arr, byStock);

        System.out.println("Report: Products sorted by stock (ascending):");
        for (Product p : arr) System.out.println("  " + p);
    }

    

    public void showInventory() {
        ensureProducts();
        System.out.println("Current Inventory:");
        for (Product p : productsArray()) System.out.println("  " + p);
    }

    public void runAll() {
        System.out.println("\n================ CAP-DS-01 RUN ALL ================\n");
        scenario1_loadProducts();
        scenario2_placeOrders();
        processNextOrderOnly();
        processNextOrderOnly();
        undoLastOnly();
        scenario4_sortReport();
       // searchDemoOnly();
    }

    // ---------------- Helpers ----------------
    private void ensureProducts() {
        if (!productsLoaded) {
            System.out.println("NOTE: Products not loaded yet. Running Scenario1 now...");
            scenario1_loadProducts();
        }
    }

    private void ensureOrders() {
        ensureProducts();
        if (!ordersPlaced) {
            System.out.println("NOTE: Orders not placed yet. Running Scenario2 now...");
            scenario2_placeOrders();
        }
    }
private Product[] productsArray() {
    return inv.allProductsArray();
}
    public void addProductManual(Scanner sc) {
    System.out.print("Enter SKU: ");
    String sku = sc.nextLine().trim();
    System.out.print("Enter Name: ");
    String name = sc.nextLine().trim();
    System.out.print("Enter Price: ");
    double price = Double.parseDouble(sc.nextLine().trim());
    System.out.print("Enter Stock: ");
    int stock = Integer.parseInt(sc.nextLine().trim());

    inv.addProduct(new Product(sku, name, price, stock));
    productsLoaded = true;
    System.out.println("Added product: " + inv.findBySku(sku));
}






// ---- Interactive Inventory ----
public void loadDefaults() {
    if (productsLoaded) {
        System.out.println("Defaults already loaded.");
        return;
    }
    scenario1_loadProducts();
}

public void listProducts() {
    ensureProducts();
    Product[] arr = inv.allProductsArray();
    if (arr.length == 0) {
        System.out.println("No products available.");
        return;
    }
    System.out.println("Product Catalog:");
    for (Product p : arr) System.out.println("  " + p);
}

public void searchProductInteractive(Scanner sc) {
    ensureProducts();
    System.out.print("Enter SKU to search: ");
    String sku = sc.nextLine().trim();

    // CO4: hash lookup
    Product p = inv.findBySku(sku);
    if (p == null) {
        System.out.println("Not found (hash lookup).");
        return;
    }
    System.out.println("Found (hash lookup): " + p);

    // CO1: binary search demo (after sorting by SKU)
    Product[] arr = inv.allProductsArray();
    Comparator<Product> bySku = (a, b) -> a.sku.compareTo(b.sku);
    Sort.mergeSort(arr, bySku);

    int idx = Search.binary(arr, new Product(sku, "", 0, 0), bySku);
    System.out.println("Binary search on sorted-by-SKU array index = " + idx);
    if (idx >= 0) System.out.println("Found (binary): " + arr[idx]);
}

// ---- Interactive Orders ----
public void startOrderManual(Scanner sc) {
    ensureProducts();
    listProducts();

    System.out.print("Enter OrderID: ");
    String oid = sc.nextLine().trim();
    System.out.print("Enter CustomerID: ");
    String cid = sc.nextLine().trim();

    currentOrder = new Order(oid, cid);
    System.out.println("Current order created: " + oid);

    while (true) {
        System.out.print("Add item? (y/n): ");
        String ans = sc.nextLine().trim().toLowerCase();
        if (!ans.equals("y")) break;

        System.out.print("  Enter SKU: ");
        String sku = sc.nextLine().trim();
        Product p = inv.findBySku(sku);
        if (p == null) {
            System.out.println("  SKU not found. Try again.");
            continue;
        }

        System.out.print("  Enter Qty: ");
        int qty = Integer.parseInt(sc.nextLine().trim());
        if (qty <= 0) {
            System.out.println("  Invalid qty.");
            continue;
        }

        currentOrder.addItem(new OrderItem(sku, qty, p.price));
        System.out.println("  Added: " + sku + " x" + qty + " (₹" + p.price + ")");
    }

    System.out.println("Current order total = ₹" + currentOrder.total());
}

public void viewCurrentOrder() {
    if (currentOrder == null) {
        System.out.println("No current order.");
        return;
    }
    System.out.println("Current Order: " + currentOrder.orderId + " (" + currentOrder.customerId + ")");
    currentOrder.items.forEach(it -> System.out.println("  " + it));
    System.out.println("Total = ₹" + currentOrder.total());
}

public void placeCurrentOrder() {
    if (currentOrder == null) {
        System.out.println("No current order. Create one first.");
        return;
    }
    orders.placeOrder(currentOrder);
    ordersPlaced = true;
    System.out.println("Placed order into queue: " + currentOrder.orderId);
    currentOrder = null;
}

// ---- Reports ----
public void sortReportInteractive(Scanner sc) {
    ensureProducts();
    Product[] arr = inv.allProductsArray();
    if (arr.length == 0) {
        System.out.println("No products to sort.");
        return;
    }

    System.out.println("Sort by: 1) Stock  2) Price  3) Name  4) SKU");
    System.out.print("Choice: ");
    String ch = sc.nextLine().trim();

    Comparator<Product> cmp;
    switch (ch) {
        case "1" -> cmp = (a, b) -> Integer.compare(a.stock, b.stock);
        case "2" -> cmp = (a, b) -> Double.compare(a.price, b.price);
        case "3" -> cmp = (a, b) -> a.name.compareToIgnoreCase(b.name);
        default  -> cmp = (a, b) -> a.sku.compareTo(b.sku);
    }

    Sort.mergeSort(arr, cmp);
    System.out.println("Sorted Products:");
    for (Product p : arr) System.out.println("  " + p);
}
}