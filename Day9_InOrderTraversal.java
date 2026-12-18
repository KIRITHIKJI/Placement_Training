package placement;

public class Day9_InOrderTraversal {

    static class Node {
        int data;
        Node left, right;

        Node(int data) {
            this.data = data;
        }
    }

    static void walk(Node n) {
        if (n == null) return;
        walk(n.left);
        System.out.print(n.data + " ");
        walk(n.right);
    }

    static Node add(Node root, int val) {
        if (root == null) {
            return new Node(val);
        }
        if (val < root.data) {
            root.left = add(root.left, val);
        } else {
            root.right = add(root.right, val);
        }
        return root;
    }

    public static void main(String[] args) {
        Node root = null;
        root = add(root, 50);
        add(root, 30);
        add(root, 70);
        add(root, 20);
        add(root, 40);

        walk(root);
    }
}
