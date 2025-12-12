import java.util.*;

import java.util.LinkedList;
import java.util.Queue;

public class BinaryNumbersQueue {
    public static void main(String[] args) {

        int N = 5;
        Queue<String> queue = new LinkedList<>();
        queue.add("1");

        System.out.println("First " + N + " binary numbers:");

        for (int i = 0; i < N; i++) {
            String current = queue.remove();
            System.out.print(current + " ");

            queue.add(current + "0");
            queue.add(current + "1");
        }
    }
}
