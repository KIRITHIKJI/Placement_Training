package placement;

import java.util.HashSet;

public class Day3_Hash {
    public static void main(String[] args) {
        HashSet<Integer> b = new HashSet<>();
        b.add(5);
        b.add(15);
        b.add(10);
        HashSet<Integer> a = new HashSet<>();
        a.add(10);
        a.add(20);
        a.add(30);
        a.add(40);
        a.add(50);
        System.out.println(a);
        System.out.println(b);
        a.addAll(b);
        System.out.println(a);
        a.add(null);
        a.add(null);
        System.out.println(a);

    }
}
