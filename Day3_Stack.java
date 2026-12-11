
package placement;

import java.util.*;

public class Day3_Stack {
    public static void main(String[] args) {

        Stack<String> list = new Stack<>();

        list.push("Java");
        list.push("Python");
        list.push("C++");
        list.push("Java");

        System.out.println(list);

        System.out.println(list.pop());
        System.out.println(list);

        System.out.println(list.peek());

        System.out.println(list.empty());

        System.out.println(list.search("Python"));

        System.out.println(list.size());

        System.out.println(list.isEmpty());

        System.out.println(list.contains("Java"));

        list.clear();
        System.out.println(list);

        System.out.println(list.isEmpty());
    }
}
