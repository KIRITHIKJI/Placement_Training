package placement;

public class Day4_StringConcat {
    public static void main(String[] args) {
        String a = "Java";
        String b = a;
        System.out.println(a);
        System.out.println(b);
        a=a.concat("lab");
        System.out.println(a);
        System.out.println(b);

    }
}
