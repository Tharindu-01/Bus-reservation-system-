package datastructures;

import model.Bus;

public class BusSearchTree {
    class Node {
        Bus bus;
        Node left, right;
        Node(Bus bus) { this.bus = bus; }
    }

    private Node root;

    public void insert(Bus bus) {
        root = insertRec(root, bus);
    }

    private Node insertRec(Node root, Bus bus) {
        if (root == null) return new Node(bus);
        if (bus.getBusId() < root.bus.getBusId())
            root.left = insertRec(root.left, bus);
        else if (bus.getBusId() > root.bus.getBusId())
            root.right = insertRec(root.right, bus);
        return root;
    }

    public Bus search(int id) {
        Node res = searchRec(root, id);
        return res == null ? null : res.bus;
    }

    private Node searchRec(Node root, int id) {
        if (root == null || root.bus.getBusId() == id) return root;
        if (id < root.bus.getBusId()) return searchRec(root.left, id);
        return searchRec(root.right, id);
    }

    
    public int size() {
        return sizeRec(root);
    }
    private int sizeRec(Node node) {
        if (node == null) return 0;
        return 1 + sizeRec(node.left) + sizeRec(node.right);
    }

    public void inorder() { inorderRec(root); }
    private void inorderRec(Node root) {
        if (root != null) {
            inorderRec(root.left);
            System.out.println("Bus: " + root.bus.getBusName());
            inorderRec(root.right);
        }
    }
}