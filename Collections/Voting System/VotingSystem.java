import java.util.*;

public class VotingSystem {
    public static void main(String[] args) {

        // 1. Store votes using HashMap
        Map<String, Integer> votes = new HashMap<>();
        votes.put("Alice", 5);
        votes.put("Bob", 3);
        votes.put("Carol", 8);

        System.out.println("Votes in HashMap (unsorted): " + votes);

        // 2. Display results in sorted order using TreeMap
        Map<String, Integer> sortedResults = new TreeMap<>(votes);
        System.out.println("Sorted Results (TreeMap): " + sortedResults);

        // 3. Maintain insertion order using LinkedHashMap
        Map<String, Integer> linkedResults = new LinkedHashMap<>();
        linkedResults.putAll(votes);
        System.out.println("Insertion Order (LinkedHashMap): " + linkedResults);
    }
}
