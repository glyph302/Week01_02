import java.util.*;
import java.util.concurrent.*;
public class FlashSaleManager {

private static ConcurrentHashMap<String, Integer> inventory = new
ConcurrentHashMap<>();
private static LinkedHashMap<Integer, Long> waitingList = new
LinkedHashMap<>();
public static void main(String[] args) {
inventory.put("IPHONE15", 1); // 1 unit left
System.out.println("User 12345: " + purchaseItem("IPHONE15",
12345)); // Success
System.out.println("User 67890: " + purchaseItem("IPHONE15",
67890)); // Waiting list
}
public static synchronized String purchaseItem(String productId, int
userId) {
int stock = inventory.getOrDefault(productId, 0);
if (stock > 0) {
inventory.put(productId, stock - 1);
return "Success. Units remaining: " + (stock - 1);
} else {
waitingList.put(userId, System.currentTimeMillis());
return "Sold out. Added to waiting list.";
}
}
}