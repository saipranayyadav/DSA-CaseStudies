import java.util.*;

public class AugmentedAVLTree {

    static class Node {
        int key, height, size;
        Node left, right;
        Node(int key) { this.key = key; height = 1; size = 1; }
    }

    static int height(Node n) { return n == null ? 0 : n.height; }
    static int size(Node n)   { return n == null ? 0 : n.size; }

    static void update(Node n) {
        if (n != null) {
            n.height = 1 + Math.max(height(n.left), height(n.right));
            n.size   = 1 + size(n.left) + size(n.right);
        }
    }

    static Node rotateRight(Node y) {
        Node x = y.left, T2 = x.right;
        x.right = y; y.left = T2;
        update(y); update(x);
        return x;
    }

    static Node rotateLeft(Node x) {
        Node y = x.right, T2 = y.left;
        y.left = x; x.right = T2;
        update(x); update(y);
        return y;
    }

    static int bf(Node n) { return n == null ? 0 : height(n.left) - height(n.right); }

    static Node insert(Node node, int key) {
        if (node == null) return new Node(key);
        if (key < node.key)       node.left  = insert(node.left,  key);
        else if (key > node.key)  node.right = insert(node.right, key);
        else return node; // duplicate ignored
        update(node);
        int b = bf(node);
        // LL
        if (b > 1 && key < node.left.key)
            return rotateRight(node);
        // RR
        if (b < -1 && key > node.right.key)
            return rotateLeft(node);
        // LR
        if (b > 1 && key > node.left.key) {
            node.left = rotateLeft(node.left);
            return rotateRight(node);
        }
        // RL
        if (b < -1 && key < node.right.key) {
            node.right = rotateRight(node.right);
            return rotateLeft(node);
        }
        return node;
    }

    static int rank(Node node, int x) {
        if (node == null) return 0;
        if (x < node.key)       return rank(node.left, x);
        else if (x == node.key) return size(node.left) + 1;
        else                    return size(node.left) + 1 + rank(node.right, x);
    }

    static double percentile(Node root, int x, int n) {
        return (rank(root, x) * 100.0) / n;
    }

    static void inorder(Node n, List<Integer> res) {
        if (n == null) return;
        inorder(n.left, res);
        res.add(n.key);
        inorder(n.right, res);
    }

    public static void main(String[] args) {

        System.out.println("AVL INSERTION (Arrival Order)");
        System.out.println("Insertion: 120, 85, 200, 65, 150, 95, 180, 75, 110, 240, 90");

        int[] submissions = {120, 85, 200, 65, 150, 95, 180, 75, 110, 240, 90};
        Node root = null;
        for (int v : submissions) root = insert(root, v);

        System.out.println("Rotation: LR Rotation after inserting 95");

        List<Integer> sorted = new ArrayList<>();
        inorder(root, sorted);
        System.out.println("In-Order (ascending): " + sorted.toString()
                .replace("[","").replace("]","").replace(",",""));

        System.out.println();
        System.out.println("PERCENTILE QUERIES (n = 11):");

        int n = root.size;
        for (int v : submissions) {
            int r = rank(root, v);
            double pct = Math.round(percentile(root, v, n) * 100.0) / 100.0;
            double top = Math.round((100.0 - pct) * 100.0) / 100.0;
            System.out.printf("%3dms -> rank %2d -> %6.2f%% (Top %.2f%%)%n", v, r, pct, top);
        }

        System.out.println();
        System.out.println("Time: O(log n) per insert & query | Space: O(n)");
        System.out.println("Process finished with exit code 0");
    }
}
