package placement;

import java.util.Scanner;

public class Day8_Recursion {

    // 1. Even numbers from 1 to n
    public static void printEven(int n) {
        if (n < 2) {
            return;
        }
        printEven(n - 1);
        if (n % 2 == 0) {
            System.out.print(n + " ");
        }
    }

    // 2. Odd numbers from 1 to n
    public static void printOdd(int n) {
        if (n < 1) {
            return;
        }
        printOdd(n - 1);
        if (n % 2 != 0) {
            System.out.print(n + " ");
        }
    }

    // 3. Even numbers from n to 1
    public static void printEvenReverse(int n) {
        if (n < 2) {
            return;
        }
        if (n % 2 == 0) {
            System.out.print(n + " ");
        }
        printEvenReverse(n - 1);
    }

    // 4. Odd numbers from n to 1
    public static void printOddReverse(int n) {
        if (n < 1) {
            return;
        }
        if (n % 2 != 0) {
            System.out.print(n + " ");
        }
        printOddReverse(n-1);
    }

    // 5. Multiplication table of n
    public static void printTable(int n, int i) {
        if (i > 10) {
            return;
        }
        System.out.println(n + " x " + i + " = " + (n * i));
        printTable(n, i + 1);
    }

    // 6. Reversed multiplication table of n
    public static void printTableReverse(int n, int i) {
        if (i < 1) {
            return;
        }
        System.out.println(n + " x " + i + " = " + (n * i));
        printTableReverse(n, i - 1);
    }

    // 7. Reverse a number
    public static int reverseNumber(int num, int rev) {
        if (num == 0) {
            return rev;
        }
        return reverseNumber(num / 10, rev * 10 + (num % 10));
    }

    // 8. Check if a number is palindrome
    public static boolean isPalindrome(int num) {
        if (num < 0) {
            return false;
        }
        return num == reverseNumber(num, 0);
    }

    // 9. Check if an integer is prime palindrome
    public static boolean isPrime(int num, int i) {
        if (num <= 1) {
            return false;
        }
        if (i * i > num) {
            return true;
        }
        if (num % i == 0) {
            return false;
        }
        return isPrime(num, i + 1);
    }

    public static boolean isPrimePalindrome(int num) {
        return isPalindrome(num) && isPrime(num, 2);
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Input
        System.out.print("Enter the values:");
        int n = sc.nextInt();

        printEven(n);
        System.out.println();

        printOdd(n);
        System.out.println();

        printEvenReverse(n);
        System.out.println();

        printOddReverse(n);
        System.out.println();

        printTable(n, 1);
        System.out.println();

        printTableReverse(n, 10);
        System.out.println();

        // Input (reverse, palindrome, and prime palindrome)
        System.out.print("Enter the values for Palindrome:");
        int num = sc.nextInt();

        System.out.println(reverseNumber(num, 0));
        System.out.println(isPalindrome(num));
        System.out.println(isPrimePalindrome(num));

        sc.close();
    }
}
