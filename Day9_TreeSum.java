package placement;

public class Day9_TreeSum {
    static class Node {
        int data;
        Node left, right;

        Node(int data) {
            this.data = data;
        }

        static int sum(Node node) {
            if (node == null) {
                return 0;
            }
            return node.data + sum(node.left) + sum(node.right);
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

        System.out.println(Node.sum(root));
    }
}
