package placement;

import java.util.Scanner;

public class Day4_Pattern {
    public static void main(String[] args) {
        for (int i = 1; i <= 4; i++) {
            for (int j = 1; j <= 4; j++) {
                System.out.print(i + " ");
            }
            System.out.println();
        }
        for (char ch = 'A'; ch <= 'D'; ch++) {
            for (int j = 1; j <= 4; j++) {
                System.out.print(ch + " ");
            }
            System.out.println();
        }
        for (char ch = 'a'; ch <= 'd'; ch++) {
            for (int j = 1; j <= 4; j++) {
                System.out.print(ch + " ");
            }
            System.out.println();
        }
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the name: ");
        String s = sc.next();
        char[] arr = s.toCharArray();
        for (int i = 0; i < arr.length; i++){
            for(int j = 0; j < arr.length; j++){
                System.out.println(arr[j] + " ");
            }
            System.out.println();
        }
        for (int i = 4; i >= 1; i--) {
            for (int j = 1; j <= i; j++) {
                System.out.print(i);
            }
            System.out.println();
        }
    }
}
