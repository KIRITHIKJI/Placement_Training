package placement;

import java.util.Scanner;

public class Day4_Notes {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the amount: ");
        int a = sc.nextInt();
        System.out.println("500 Notes--------> " + a/500);
        a %= 500;
        System.out.println("200 Notes--------> " + a/200);
        a %= 200;
        System.out.println("100 Notes--------> " + a/100);
        a %= 100;
        System.out.println("50 Notes--------> " + a/50);
        a %= 50;
        System.out.println("20 Notes--------> " + a/20);
        a %= 20;
        System.out.println("5 Notes--------> " + a/5);
        a %= 5;
        System.out.println("2 Notes--------> " + a/2);
        a %= 2;
        System.out.println("1 Notes--------> " + a/1);
        a %= 1;


    }
}
