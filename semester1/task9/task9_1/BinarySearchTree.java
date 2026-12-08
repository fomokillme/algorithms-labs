public class BinarySearchTree {
    private Node root;

    public void insert(int key) {
        root = insert(root, key);
    }

    private Node insert(Node node, int key) {
        if (node == null) {
            return new Node(key);
        }
        if (key < node.key) {
            node.left = insert(node.left, key);
        } else if (key > node.key) {
            node.right = insert(node.right, key);
        }
        return node;
    }

    public void delete(int key) {
        root = delete(root, key);
    }

    private Node delete(Node node, int key) {
        if (node == null) {
            return null;
        }
        if (key < node.key) {
            node.left = delete(node.left, key);
        } else if (key > node.key) {
            node.right = delete(node.right, key);
        } else {
            if (node.left == null) {
                return node.right;
            }
            if (node.right == null) {
                return node.left;
            }
            Node successor = minimum(node.right);
            node.key = successor.key;
            node.right = delete(node.right, successor.key);
        }
        return node;
    }

    private Node minimum(Node node) {
        while (node.left != null) {
            node = node.left;
        }
        return node;
    }

    public boolean has(int key) {
        Node node = root;
        while (node != null) {
            if (key == node.key) {
                return true;
            }
            if (key < node.key) {
                node = node.left;
            } else {
                node = node.right;
            }
        }
        return false;
    }

    public Integer next(int key) {
        Integer candidate = null;
        Node node = root;
        while (node != null) {
            if (node.key > key) {
                candidate = node.key;
                node = node.left;
            } else {
                node = node.right;
            }
        }
        return candidate;
    }

    public Integer prev(int key) {
        Integer candidate = null;
        Node node = root;
        while (node != null) {
            if (node.key < key) {
                candidate = node.key;
                node = node.right;
            } else {
                node = node.left;
            }
        }
        return candidate;
    }

    private static class Node {
        private int key;
        private Node left;
        private Node right;

        Node(int key) {
            this.key = key;
        }
    }
}
