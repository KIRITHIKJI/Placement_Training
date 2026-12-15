package placement;

public class Day4_StringBuildin {
    public static void main(String[] args) {

                String str = "Hello World";
                String str2 = "hello world";

                System.out.println(str.length());
                System.out.println(str.charAt(0));
                System.out.println(str.substring(6));
                System.out.println(str.substring(0, 5));
                System.out.println(str.equals(str2));
                System.out.println(str.equalsIgnoreCase(str2));
                System.out.println(str.compareTo(str2));
                System.out.println(str.contains("World"));
                System.out.println(str.indexOf("o"));
                System.out.println(str.lastIndexOf("o"));
                System.out.println(str.startsWith("Hello"));
                System.out.println(str.endsWith("World"));
                System.out.println(str.toUpperCase());
                System.out.println(str.toLowerCase());
            }
        }
