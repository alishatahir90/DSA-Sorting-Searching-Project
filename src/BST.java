public class BST {

    static class Node {
        int data;
        Node left, right;

        Node(int value) {
            data = value;
        }
    }

    static Node insert(Node root, int value) {
        if (root == null)
            return new Node(value);

        if (value < root.data)
            root.left = insert(root.left, value);
        else if (value > root.data)
            root.right = insert(root.right, value);

        return root;
    }

    static boolean search(Node root, int target) {
        if (root == null)
            return false;

        if (root.data == target)
            return true;

        if (target < root.data)
            return search(root.left, target);

        return search(root.right, target);
    }

    public static void main(String[] args) {

        Node root = null;

        int values[] = {50, 30, 70, 20, 40, 60, 80};

        for (int value : values)
            root = insert(root, value);

        int target = 60;

        long start = System.nanoTime();
        boolean found = search(root, target);
        long end = System.nanoTime();

        if (found)
            System.out.println("Element Found: " + target);
        else
            System.out.println("Element Not Found!");

        System.out.println("Execution Time: "
            + (end - start) / 1_000_000.0 + " ms");
    }
}