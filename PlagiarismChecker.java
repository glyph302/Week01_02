import java.util.*;
public class PlagiarismChecker {
private static Map<String, Set<String>> ngramMap = new HashMap<>();
public static void main(String[] args) {
String original = "the quick brown fox jumps over";
String submission = "the quick brown fox leaps high";
index("Doc_089", original);
checkSimilarity(submission);
}
public static void index(String docId, String text) {
String[] words = text.split(" ");
for (int i = 0; i <= words.length - 3; i++) { // Using 3-grams
String gram = words[i] + " " + words[i+1] + " " +

words[i+2];

ngramMap.computeIfAbsent(gram, k -> new

HashSet<>()).add(docId);
}
}
public static void checkSimilarity(String text) {

String[] words = text.split(" ");
int matches = 0;
for (int i = 0; i <= words.length - 3; i++) {
String gram = words[i] + " " + words[i+1] + " " +

words[i+2];

if (ngramMap.containsKey(gram)) matches++;
}
System.out.println("Matching n-grams found: " + matches);
}
}