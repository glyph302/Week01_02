import java.util.*;
public class DNSCache {
static class DNSEntry {
String ip;
long expiryTime;
DNSEntry(String ip, int ttlSeconds) {
this.ip = ip;
this.expiryTime = System.currentTimeMillis() + (ttlSeconds *

1000);
}
}
private static Map<String, DNSEntry> cache = new HashMap<>();
public static void main(String[] args) throws InterruptedException {

cache.put("google.com", new DNSEntry("172.217.14.206", 1)); // 
System.out.println("Resolve 1: " + resolve("google.com"));
Thread.sleep(1100); // Wait for expiration
System.out.println("Resolve 2: " + resolve("google.com"));
}
public static String resolve(String domain) {
DNSEntry entry = cache.get(domain);
if (entry != null && System.currentTimeMillis() <
entry.expiryTime) {

return entry.ip + " (Cache HIT)";
}
return "Cache MISS/EXPIRED. Querying Upstream...";
}
}