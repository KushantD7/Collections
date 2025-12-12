import java.util.*;

import java.util.LinkedList;
import java.util.Queue;

public class ReverseQueue {

    // Recursive function to reverse the queue
    public static void reverseQueue(Queue<Integer> q) {
        if (q.isEmpty()) return;

        int front = q.remove();
        reverseQueue(q);
        q.add(front);
    }

    public static void main(String[] args) {

        Queue<Integer> queue = new LinkedList<>();
        queue.add(10);
        queue.add(20);
        queue.add(30);

        reverseQueue(queue);

        System.out.println("Reversed Queue: " + queue);
    }
}
