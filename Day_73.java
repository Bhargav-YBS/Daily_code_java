import java.util.*;
public class Main {
    static class Node {
        int data;
        Node left, right;

        Node(int value) {
            data = value;
            left = right = null;
        }
    }
    static Node root = null;
    // 1. INSERTION
    static void insert(int value) {
        Node newNode = new Node(value);
        if (root == null) {
            root = newNode;
            return;
        }
        Queue<Node> q = new LinkedList<>();
        q.add(root);
        while (!q.isEmpty()){
            Node temp = q.remove();
            if (temp.left == null) {
                temp.left = newNode;
                return;
            } else {
                q.add(temp.left);
            }

            if (temp.right == null) {
                temp.right = newNode;
                return;
            } else {
                q.add(temp.right);
            }
        }
    }
    // 2. DELETION
    static void delete(int value) {
        if (root == null) {
            System.out.println("Tree is empty");
            return;
        }
        Queue<Node> q = new LinkedList<>();
        q.add(root);
        Node target = null;
        Node last = null;
        Node parentOfLast = null;
        while (!q.isEmpty()) {
            Node temp = q.remove();
            if (temp.data == value && target == null) {
                target = temp;
            }
            if (temp.left != null) {
                parentOfLast = temp;
                last = temp.left;
                q.add(temp.left);
            }
            if (temp.right != null) {
                parentOfLast = temp;
                last = temp.right;
                q.add(temp.right);
            }
        }

        if (target == null) {
            System.out.println("Element not found");
            return;
        }
        // If only root exists
        if (last == null) {
            root = null;
            return;
        }
        // Replace target with deepest rightmost node
        target.data = last.data;

        // Remove deepest rightmost node
        if (parentOfLast.right == last) {
            parentOfLast.right = null;
        } else {
            parentOfLast.left = null;
        }
        System.out.println(value + " deleted");
    }
    // 3. SEARCHING
    static void search(int value) {

        if (root == null) {
            System.out.println("Tree is empty");
            return;
        }
        Queue<Node> q = new LinkedList<>();
        q.add(root);
        while (!q.isEmpty()) {
            Node temp = q.remove();
            if (temp.data == value) {
                System.out.println(value + " found");
                return;
            }
            if (temp.left != null) {
                q.add(temp.left);
            }
            if (temp.right != null) {
                q.add(temp.right);
            }
        }
        System.out.println(value + " not found");
    }
    // DISPLAY TREE (LEVEL ORDER)
    static void display() {
        if (root == null) {
            System.out.println("Tree is empty");
            return;
        }
        Queue<Node> q = new LinkedList<>();
        q.add(root);
        while (!q.isEmpty()) {
            Node temp = q.remove();
            System.out.print(temp.data + " ");
            if (temp.left != null) {
                q.add(temp.left);
            }
            if (temp.right != null) {
                q.add(temp.right);
            }
        }
        System.out.println();
    }
    public static void main(String[] args) {
        // Insertion
        insert(10);
        insert(20);
        insert(30);
        insert(40);
        insert(50);
        insert(60);
        System.out.println("Binary Tree:");
        display();
        // Searching
        search(30);
        search(100);
        // Deletion
        delete(20);
        System.out.println("After deletion:");
        display();
    }
}
