import java.util.*;
public class FraudDetector {
public static void main(String[] args) {
int[] transactions = {500, 300, 200, 100};
int target = 500;
findTwoSum(transactions, target);
}
public static void findTwoSum(int[] amounts, int target) {
Map<Integer, Integer> complementMap = new HashMap<>(); // complement -> index [cite: 248]
for (int i = 0; i < amounts.length; i++) {
int complement = target - amounts[i];
if (complementMap.containsKey(complement)) {
System.out.println("Fraud Pattern Found: " + amounts[i] + " + " + complement + " = " + target);

}
complementMap.put(amounts[i], i);
}
}
}