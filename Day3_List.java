package placement;

import java.util.*;

public class Day3_List {
    public static void main(String[] args) {
        ArrayList<Integer> a = new ArrayList<>();
        a.add(10);
        a.add(20);
        System.out.println(a.add(30));

        a.add(0,5);
        System.out.println(a);

        System.out.println(a.get(3));

        System.out.println(a.set(0,12));
        System.out.println(a);

        a.remove(0);
        System.out.println(a);

        System.out.println(a.contains(20));

        System.out.println(a.lastIndexOf(20));

        System.out.println(a.size());

        a.retainAll(Arrays.asList(20,30));
        System.out.println(a);

        a.clear();
        System.out.println(a);

        a.add(10); a.add(20); a.add(30);
        System.out.println(a);

        ArrayList<Integer> b = new ArrayList<>();
        b.addAll(a);
        System.out.println(b);

        a.removeAll(a);
        System.out.println(a);

        System.out.println(a.isEmpty());

    }
}
