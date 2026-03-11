import java.util.*;
public class RateLimiter {
static class ClientSession {
int count = 0;
long lastReset = System.currentTimeMillis();

}
private static Map<String, ClientSession> clients = new HashMap<>();
private static final int MAX_REQUESTS = 1000;
public static void main(String[] args) {
System.out.println("Request 1: " + allowRequest("client_abc"));
System.out.println("Request 2: " + allowRequest("client_abc"));
}
public static boolean allowRequest(String clientId) {
ClientSession session = clients.computeIfAbsent(clientId, k ->
new ClientSession());
// Reset every hour
if (System.currentTimeMillis() - session.lastReset > 3600000) {
session.count = 0;
session.lastReset = System.currentTimeMillis();
}
if (session.count < MAX_REQUESTS) {
session.count++;
return true;
}
return false;
}
}