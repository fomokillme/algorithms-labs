import java.util.Scanner;

public class Main {
    static class Node {
        int key;
        Node left, right;

        Node(int key) {
            this.key = key;
        }
    }

    static Node insert(Node node, int x) {
        if (node == null) return new Node(x);

        if (x < node.key) {
            node.left = insert(node.left, x);
        } else if (x > node.key) {
            node.right = insert(node.right, x);
        }

        return node;
    }

    static boolean has(Node node, int x) {
        if (node == null) return false;
        if (x == node.key) return true;
        if (x < node.key) return has(node.left, x);

        return has(node.right, x);
    }

    static Node delete(Node node, int x) {
        if (node == null) return null;

        if (x < node.key) {
            node.left = delete(node.left, x);
        } else if (x > node.key) {
            node.right = delete(node.right, x);
        } else {
            if (node.left == null) return node.right;
            if (node.right == null) return node.left;

            Node min = node.right;

            while (min.left != null) {
                min = min.left;
            }

            node.key = min.key;
            node.right = delete(node.right, min.key);
        }

        return node;
    }

    static Node next(Node node, int x) {
        Node result = null;

        while (node != null) {
            if (node.key > x) {
                result = node;
                node = node.left;
            } else {
                node = node.right;
            }
        }

        return result;
    }

    static Node prev(Node node, int x) {
        Node result = null;

        while (node != null) {
            if (node.key < x) {
                result = node;
                node = node.right;
            } else {
                node = node.left;
            }
        }

        return result;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Node root = null;

        while (sc.hasNext()) {
            String command = sc.next();
            int x = sc.nextInt();

            switch (command) {
                case "insert":
                    root = insert(root, x);
                    break;
                case "delete":
                    root = delete(root, x);
                    break;
                case "has":
                    System.out.println(has(root, x) ? "t" : "f");
                    break;
                case "next":
                    Node a = next(root, x);
                    System.out.println(a == null ? "none" : a.key);
                    break;
                case "prev":
                    Node b = prev(root, x);
                    System.out.println(b == null ? "none" : b.key);
                    break;
            }
        }

        sc.close();
    }
}
