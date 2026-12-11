
package placement;

import java.util.*;

public class Day3_Vector {
    public static void main(String[] args) {

        Vector<String> list = new Vector<>();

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

        Vector<String> anotherList = new Vector<>();
        anotherList.add("SQL");
        anotherList.add("React");

        list.addAll(anotherList);
        System.out.println(list);

        System.out.println(list.capacity());

        list.addFirst("C");
        System.out.println(list);

        list.addLast("Java");
        System.out.println(list);

        System.out.println(list.elementAt(2));

        list.removeElement("Python");
        System.out.println(list);

        list.removeAll(anotherList);
        System.out.println(list);

        list.clear();
        System.out.println(list);

        System.out.println(list.isEmpty());


    }
}

