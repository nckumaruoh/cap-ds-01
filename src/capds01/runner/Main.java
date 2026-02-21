package capds01.runner;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        ScenarioRunner r = new ScenarioRunner();
        Scanner sc = new Scanner(System.in);
         System.out.println("NOTE: Do not use Java Collections (HashMap/ArrayList/LinkedList/PriorityQueue) for DS implementation.");
          System.out.println("Use only your ds/* classes as required for CO1-CO4.\n");      
        while (true) {
            System.out.println("\nCAP-DS-01 E-Commerce DS Engine (Interactive Menu)");
            System.out.println("1) Load Default Products");
            System.out.println("2) Add Product (manual)");
            System.out.println("3) List Products");
            System.out.println("4) Search Product (enter SKU)");
            System.out.println("5) Create Current Order (manual)");
            System.out.println("6) View Current Order");
            System.out.println("7) Place Current Order into Queue");
            System.out.println("8) Process Next Order (Queue)");
            System.out.println("9) Undo Last Stock Action (Stack)");
            System.out.println("10) Sort Report (choose field)");
            System.out.println("11) Process ALL Pending Orders");
System.out.println("12) CO1 Timing Demo (Insertion vs Merge)");
System.out.println("13) Print CO Mapping");
            System.out.println("0) Exit");
            System.out.print("Choice: ");

            String ch = sc.nextLine().trim();
            if (ch.equals("0")) break;

            switch (ch) {
                case "1" -> r.loadDefaults();
                case "2" -> r.addProductManual(sc);
                case "3" -> r.listProducts();
                case "4" -> r.searchProductInteractive(sc);
                case "5" -> r.startOrderManual(sc);
                case "6" -> r.viewCurrentOrder();
                case "7" -> r.placeCurrentOrder();
                case "8" -> r.processNextOrderOnly();
                case "9" -> r.undoLastOnly();
                case "10" -> r.sortReportInteractive(sc);
                case "11" -> r.processAllPendingOrders();
                case "12" -> r.timingDemoSorts(sc);
                case "13" -> r.printCOMapping();
                default -> System.out.println("Invalid choice.");
            }
        }

        sc.close();
        System.out.println("Exited.");
    }
}