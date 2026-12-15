package placement;

public class Day5_Methods {
    String name;
    int age;
    String branch;
    public static void main(String[] args) {
        Day5_Methods m1 = new Day5_Methods();
        m1.name = "Pavada";
        m1.age = 222;
        m1.branch = "CSE";
        System.out.println("PlayGround Head name: " + m1.name);
        System.out.println("age: " + m1.age);
        System.out.println("Branch: " + m1.branch);
        Day5_Methods m2 = new Day5_Methods();
        m2.name = "Pavada Mahgal";
        m2.age = 20;
        m2.branch = "CSE";
        System.out.println("PlayGround Head name Part 2: " + m2.name);
        System.out.println("age: " + m2.age);
        System.out.println("Branch: " + m2.branch);
    }
}
