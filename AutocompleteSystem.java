import java.util.*;
public class AutocompleteSystem {
private static Map<String, Integer> queryFrequency = new
HashMap<>();
public static void main(String[] args) {
updateFrequency("java tutorial");
updateFrequency("java tutorial");
updateFrequency("javascript");
System.out.println("Top suggestions for 'java':");
search("java").forEach(System.out::println);
}

public static void updateFrequency(String query) {
queryFrequency.put(query, queryFrequency.getOrDefault(query, 0)
+ 1);
}
public static List<String> search(String prefix) {
List<String> results = new ArrayList<>();
for (String query : queryFrequency.keySet()) {
if (query.startsWith(prefix)) {
results.add(query + " (" + queryFrequency.get(query) + "searches)");
}
}
// Sort by frequency descending
results.sort((a, b) -> Integer.compare(
Integer.parseInt(b.replaceAll("\\D+", "")),
Integer.parseInt(a.replaceAll("\\D+", "")))
);
return results.subList(0, Math.min(results.size(), 10));
}
}