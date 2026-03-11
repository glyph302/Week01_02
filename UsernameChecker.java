import java.util.*;
public class UsernameChecker {
private static Map<String, Integer> userRegistry = new HashMap<>();
private static Map<String, Integer> attemptTracker = new
HashMap<>();
public static void main(String[] args) {
userRegistry.put("john_doe", 101); // Pre-existing user
System.out.println("Is 'jane_smith' available? " +
checkAvailability("jane_smith"));
System.out.println("Is 'john_doe' available? " +
checkAvailability("john_doe"));
System.out.println("Suggestions for 'john_doe': " +
suggestAlternatives("john_doe"));
}
public static boolean checkAvailability(String username) {
attemptTracker.put(username,
attemptTracker.getOrDefault(username, 0) + 1);
return !userRegistry.containsKey(username);
}
public static List<String> suggestAlternatives(String username) {
List<String> alts = new ArrayList<>();
int suffix = 1;
while (alts.size() < 3) {
String candidate = username + suffix;
if (!userRegistry.containsKey(candidate))

alts.add(candidate);
suffix++;
}
return alts;
}
}