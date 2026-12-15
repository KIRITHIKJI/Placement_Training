package placement;

import java.util.Arrays;

public class Day4_StringJoin {
    public static void main(String[] args) {
        String s = String.join("-","red","blue","green");
        System.out.println(s);

        int num =123;
        String ss = String.valueOf(num);
        System.out.println(ss);

        String sss = "Hi";
        System.out.println(sss.repeat(5));

        System.out.println(s.toCharArray());

        System.out.println(s.isBlank());

        String a = "red blue green";
        System.out.println(Arrays.toString(a.split(" ")));
        char[] b = a.toCharArray();
        System.out.println(Arrays.toString(b));

        String c = "a1b2c3";
        System.out.println(c.replaceAll("[0-9]"," "));

        String d = "banana";
        System.out.println(d.replace("a","o"));

        String e = " java ";
        System.out.println(e.strip());

    }
}
