package placement;

public class Day9_Tree {
    static class Node {
        int data;
        Node left, right;
        int temp = 0;

        Node(int data) {
            this.data = data;
        }

        int count(Node node) {
            if (node != null) {
                temp++;
                count(node.left);
                count(node.right);
            }
            return temp;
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

        System.out.println(root.count(root));
    }
}
