package placement;

import java.util.Scanner;

public class Day6_LL2 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter number of nodes for list 1: ");
        int n = sc.nextInt();

        Node head = null;
        Node tail = null;

        System.out.println("Enter " + n + " elements for list 1:");
        for (int i = 0; i < n; i++) {
            int val = sc.nextInt();
            Node newNode = new Node(val);
            if (head == null) {
                head = newNode;
                tail = newNode;
            } else {
                tail.next = newNode;
                tail = newNode;
            }
        }

        System.out.println("Summation of the nodes is " + sumOfNodes(head));
        System.out.println("Summation of even numbers is " + sumOfEven(head));
        System.out.println("Summation of odd numbers is " + sumOfOdd(head));
        System.out.println("Maximum value is " + maxOfNodes(head));
        System.out.println("Minimum value is " + minOfNodes(head));
        System.out.println("Is palindrome: " + isPalindrome(head));

        head = reverseList(head);
        System.out.print("Reversed list is ");
        printList(head);

        sortList(head);
        System.out.print("Sorted list is ");
        printList(head);

        System.out.print("Enter number of nodes for list 2: ");
        int m = sc.nextInt();

        Node head2 = null;
        Node tail2 = null;

        System.out.println("Enter " + m + " elements for list 2:");
        for (int i = 0; i < m; i++) {
            int val = sc.nextInt();
            Node newNode = new Node(val);
            if (head2 == null) {
                head2 = newNode;
                tail2 = newNode;
            } else {
                tail2.next = newNode;
                tail2 = newNode;
            }
        }

        sortList(head2);
        Node mergedHead = mergeLists(head, head2);
        System.out.print("Merged sorted list is ");
        printList(mergedHead);

        sc.close();
    }

    static class Node {
        int data;
        Node next;

        Node(int data) {
            this.data = data;
            this.next = null;
        }
    }

    public static int sumOfNodes(Node head) {
        int sum = 0;
        Node current = head;

        while (current != null) {
            sum += current.data;
            current = current.next;
        }

        return sum;
    }

    public static int sumOfEven(Node head) {
        int sum = 0;
        Node current = head;

        while (current != null) {
            if (current.data % 2 == 0) {
                sum += current.data;
            }
            current = current.next;
        }

        return sum;
    }

    public static int sumOfOdd(Node head) {
        int sum = 0;
        Node current = head;

        while (current != null) {
            if (current.data % 2 != 0) {
                sum += current.data;
            }
            current = current.next;
        }

        return sum;
    }

    public static int maxOfNodes(Node head) {
        if (head == null) {
            return Integer.MIN_VALUE;
        }

        int max = head.data;
        Node current = head.next;

        while (current != null) {
            if (current.data > max) {
                max = current.data;
            }
            current = current.next;
        }

        return max;
    }

    public static int minOfNodes(Node head) {
        if (head == null) {
            return Integer.MAX_VALUE;
        }

        int min = head.data;
        Node current = head.next;

        while (current != null) {
            if (current.data < min) {
                min = current.data;
            }
            current = current.next;
        }

        return min;
    }

    public static boolean isPalindrome(Node head) {
        int count = 0;
        Node current = head;

        while (current != null) {
            count++;
            current = current.next;
        }

        int[] arr = new int[count];
        current = head;

        for (int i = 0; i < count; i++) {
            arr[i] = current.data;
            current = current.next;
        }

        int left = 0;
        int right = count - 1;

        while (left < right) {
            if (arr[left] != arr[right]) {
                return false;
            }
            left++;
            right--;
        }

        return true;
    }

    public static Node reverseList(Node head) {
        Node prev = null;
        Node current = head;
        Node next = null;

        while (current != null) {
            next = current.next;
            current.next = prev;
            prev = current;
            current = next;
        }

        return prev;
    }

    public static void sortList(Node head) {
        Node current = head;

        while (current != null) {
            Node index = current.next;

            while (index != null) {
                if (current.data > index.data) {
                    int temp = current.data;
                    current.data = index.data;
                    index.data = temp;
                }
                index = index.next;
            }

            current = current.next;
        }
    }

    public static Node mergeLists(Node head1, Node head2) {
        if (head1 == null) {
            return head2;
        }
        if (head2 == null) {
            return head1;
        }

        Node head = null;
        Node tail = null;

        while (head1 != null && head2 != null) {
            Node temp;
            if (head1.data <= head2.data) {
                temp = head1;
                head1 = head1.next;
            } else {
                temp = head2;
                head2 = head2.next;
            }

            if (head == null) {
                head = temp;
                tail = temp;
            } else {
                tail.next = temp;
                tail = temp;
            }
        }

        if (head1 != null) {
            tail.next = head1;
        } else {
            tail.next = head2;
        }

        return head;
    }

    public static void printList(Node head) {
        Node current = head;

        while (current != null) {
            System.out.print(current.data + " ");
            current = current.next;
        }

        System.out.println();
    }
}
