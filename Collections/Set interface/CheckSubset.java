import java.util.*;
import java.util.HashSet;

public class CheckSubset {
    public static void main(String[] args) {

        HashSet<Integer> set1 = new HashSet<>();
        set1.add(2);
        set1.add(3);

        HashSet<Integer> set2 = new HashSet<>();
        set2.add(1);
        set2.add(2);
        set2.add(3);
        set2.add(4);

        boolean isSubset = set2.containsAll(set1);

        System.out.println("Is Set1 a subset of Set2? " + isSubset);
    }
}

