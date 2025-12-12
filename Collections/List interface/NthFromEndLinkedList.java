import java.util.*;

public class NthFromEndLinkedList {
    public static void main(String[] args) {

        LinkedList<String> list = new LinkedList<>(Arrays.asList("A", "B", "C", "D", "E"));
        int n = 2;

        // Two-pointer approach
        int fast = 0;
        int slow = 0;

        // Move fast pointer n steps ahead
        for (int i = 0; i < n; i++) {
            fast++;
        }

        // Move both pointers until fast reaches the end
        while (fast < list.size()) {
            fast++;
            slow++;
        }

        System.out.println("Nth Element from End: " + list.get(slow));
    }
}
