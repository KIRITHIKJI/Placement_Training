package placement;

import java.util.Scanner;
public class Day4_Patten2 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter rows for Pattern 1: ");
        int n1 = sc.nextInt();

        for (int i = n1; i >= 1; i--) {
            for (int j = 1; j <= i; j++) {
                System.out.print(i + " ");
            }
            System.out.println();
        }

        System.out.println();

        System.out.println("************************");
        System.out.print("Enter rows for Pattern 2: ");
        int n2 = sc.nextInt();

        for (int i = n2; i >= 1; i--) {
            for (int j = i; j >= 1; j--) {
                System.out.print(j + " ");
            }
            System.out.println();
        }

        String word = "java";
        System.out.println("******************");

        for (int i = word.length(); i >= 1; i--) {
            for (int j = 0; j < i; j++) {
                System.out.print(word.charAt(j) + " ");
            }
            System.out.println();
        }

        sc.close();

    }
}
