package placement;

import java.util.*;

public class Day3_List2 {
    public static void main(String[] args) {

        LinkedList<String> list = new LinkedList<>();

        list.add("Java");
        list.add("Python");
        list.add("C++");
        list.add("Java");

        System.out.println(list);

        list.add(1, "HTML");
        System.out.println(list);

        System.out.println(list.get(2));

        list.set(2, "JavaScript");
        System.out.println(list);

        System.out.println(list.lastIndexOf("Java"));

        System.out.println(list.size());

        System.out.println(list.isEmpty());

        LinkedList<String> anotherList = new LinkedList<>();
        anotherList.add("SQL");
        anotherList.add("React");

        list.addAll(anotherList);
        System.out.println(list);

        list.removeAll(anotherList);
        System.out.println(list);

        System.out.println(list.getFirst());

        list.removeFirst();
        System.out.println(list);

        list.removeLast();
        System.out.println(list);

        list.clear();
        System.out.println(list);

        System.out.println(list.isEmpty());
    }
}
