import java.util.*;

import java.util.LinkedList;
import java.util.Queue;

public class StackUsingQueues {

    static class MyStack {
        Queue<Integer> q1 = new LinkedList<>();
        Queue<Integer> q2 = new LinkedList<>();

        // Push operation
        void push(int x) {
            q1.add(x);
        }

        // Pop operation
        int pop() {
            if (q1.isEmpty()) return -1;

            while (q1.size() > 1) {
                q2.add(q1.remove());
            }
            int top = q1.remove();

            // Swap queues
            Queue<Integer> temp = q1;
            q1 = q2;
            q2 = temp;

            return top;
        }

        // Top operation
        int top() {
            if (q1.isEmpty()) return -1;

            while (q1.size() > 1) {
                q2.add(q1.remove());
            }
            int top = q1.remove();
            q2.add(top); // put it back

            // Swap queues
            Queue<Integer> temp = q1;
            q1 = q2;
            q2 = temp;

            return top;
        }

        boolean isEmpty() {
            return q1.isEmpty();
        }
    }

    public static void main(String[] args) {

        MyStack stack = new MyStack();
        stack.push(1);
        stack.push(2);
        stack.push(3);

        System.out.println("Top element: " + stack.top()); // 3
        System.out.println("Pop element: " + stack.pop()); // 3
        System.out.println("Top element after pop: " + stack.top()); // 2
    }
}

