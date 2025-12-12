import java.util.*;

import java.util.PriorityQueue;

class Patient implements Comparable<Patient> {
    String name;
    int severity; // higher value = higher priority

    Patient(String name, int severity) {
        this.name = name;
        this.severity = severity;
    }

    @Override
    public int compareTo(Patient other) {
        return other.severity - this.severity; // descending order
    }
}

public class HospitalTriage {
    public static void main(String[] args) {

        PriorityQueue<Patient> pq = new PriorityQueue<>();
        pq.add(new Patient("John", 3));
        pq.add(new Patient("Alice", 5));
        pq.add(new Patient("Bob", 2));

        System.out.println("Treatment order:");
        while (!pq.isEmpty()) {
            System.out.println(pq.remove().name);
        }
    }
}

