import java.util.*;

public class CircularBuffer {
    static class CircularQueue {
        int[] buffer;
        int size, front = 0, rear = 0, count = 0;

        CircularQueue(int size) {
            this.size = size;
            buffer = new int[size];
        }

        void insert(int val) {
            if (count == size) { // buffer full, overwrite oldest
                front = (front + 1) % size;
            } else {
                count++;
            }
            buffer[rear] = val;
            rear = (rear + 1) % size;
        }

        void display() {
            System.out.print("Buffer: [");
            for (int i = 0; i < count; i++) {
                System.out.print(buffer[(front + i) % size]);
                if (i < count - 1) System.out.print(", ");
            }
            System.out.println("]");
        }
    }

    public static void main(String[] args) {

        CircularQueue cb = new CircularQueue(3);

        cb.insert(1);
        cb.insert(2);
        cb.insert(3);
        cb.display(); // [1, 2, 3]

        cb.insert(4); // overwrite oldest
        cb.display(); // [2, 3, 4]

        cb.insert(5);
        cb.display(); // [3, 4, 5]
    }
}

