import java.util.*;

public class Problem2_FlashSaleInventory {

    // product -> stock
    static HashMap<String, Integer> inventory = new HashMap<>();

    // product -> waiting list (FIFO)
    static HashMap<String, Queue<Integer>> waitingList = new HashMap<>();

    public static void main(String[] args) {

        // Initialize stock
        inventory.put("IPHONE15_256GB", 3);
        waitingList.put("IPHONE15_256GB", new LinkedList<>());

        // Simulate purchases
        purchaseItem("IPHONE15_256GB", 101);
        purchaseItem("IPHONE15_256GB", 102);
        purchaseItem("IPHONE15_256GB", 103);
        purchaseItem("IPHONE15_256GB", 104); // goes to waiting
        purchaseItem("IPHONE15_256GB", 105); // goes to waiting

        // Check stock
        checkStock("IPHONE15_256GB");
    }

    // Check stock
    public static void checkStock(String productId) {
        System.out.println("\nStock for " + productId + ": " + inventory.get(productId));
    }

    // Purchase (synchronized to prevent overselling)
    public static synchronized void purchaseItem(String productId, int userId) {

        int stock = inventory.getOrDefault(productId, 0);

        if (stock > 0) {
            inventory.put(productId, stock - 1);
            System.out.println("User " + userId + " → Purchase SUCCESS (" + (stock - 1) + " left)");
        } else {
            Queue<Integer> queue = waitingList.get(productId);
            queue.add(userId);
            System.out.println("User " + userId + " → Added to WAITING LIST (Position " + queue.size() + ")");
        }
    }
}