package placement;

public class Day5_LL1 {
    static class Node {
        int val;
        Node next;

        Node(int val) {
            this.val = val;
        }
    }

    static class DNode {
        int val;
        DNode prev;
        DNode next;

        DNode(int val) {
            this.val = val;
        }
    }

    public static void main(String[] args) {
        Node head = build(10, 20, 30);
        display(head);

        DNode dHead = buildDoubly(10, 20, 30);
        displayForward(dHead);
        displayBackward(dHead);
    }

    static Node build(int... values) {
        Node head = null, tail = null;
        for (int value : values) {
            Node node = new Node(value);
            if (head == null) {
                head = node;
            } else {
                tail.next = node;
            }
            tail = node;
        }
        return head;
    }

    static void display(Node head) {
        if (head == null) {
            System.out.println("empty");
            return;
        }
        Node cur = head;
        do {
            System.out.print(cur.val + " ");
            cur = cur.next;
        } while (cur != null);
        System.out.println();
    }

    static DNode buildDoubly(int... values) {
        DNode head = null, tail = null;
        for (int value : values) {
            DNode node = new DNode(value);
            if (head == null) {
                head = node;
            } else {
                tail.next = node;
                node.prev = tail;
            }
            tail = node;
        }
        return head;
    }

    static void displayForward(DNode head) {
        if (head == null) {
            System.out.println("empty");
            return;
        }
        DNode cur = head;
        do {
            System.out.print(cur.val + " ");
            cur = cur.next;
        } while (cur != null);
        System.out.println();
    }

    static void displayBackward(DNode head) {
        if (head == null) {
            System.out.println("empty");
            return;
        }
        DNode cur = head;
        while (cur.next != null) {
            cur = cur.next;
        }
        do {
            System.out.print(cur.val + " ");
            cur = cur.prev;
        } while (cur != null);
        System.out.println();
    }
}
