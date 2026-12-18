package placement;

public class Day9_TreeEvenSum {
    static class Node {
        int data;
        Node left, right;

        Node(int data) {
            this.data = data;
        }

        static int sumEven(Node node) {
            if (node == null) {
                return 0;
            }
            int current = (node.data % 2 == 0) ? node.data : 0;
            return current + sumEven(node.left) + sumEven(node.right);
        }
    }

    public static void main(String[] args) {
        Node root = new Node(1);
        root.left = new Node(2);
        root.left.left = new Node(4);
        root.left.right = new Node(5);
        root.right = new Node(3);
        root.right.left = new Node(6);
        root.right.right = new Node(7);

        System.out.println(Node.sumEven(root));
    }
}
