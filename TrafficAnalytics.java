import java.util.*;
public class TrafficAnalytics {
private static Map<String, Integer> pageViews = new HashMap<>();
private static Map<String, Set<String>> uniqueVisitors = new
HashMap<>();
public static void main(String[] args) {
log("/home", "user_1");
log("/home", "user_2");
log("/home", "user_1"); // Duplicate user
System.out.println("Total views for /home: " +
pageViews.get("/home"));
System.out.println("Unique visitors for /home: " +
uniqueVisitors.get("/home").size());
}
public static void log(String url, String userId) {
pageViews.put(url, pageViews.getOrDefault(url, 0) + 1);
uniqueVisitors.computeIfAbsent(url, k -> new
HashSet<>()).add(userId);
}
}