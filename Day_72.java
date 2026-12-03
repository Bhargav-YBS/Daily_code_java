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
    // INSERT operation
    static Node insert(Node root, int value) {
        if (root == null) {
            return new Node(value);
        }

        if (value < root.data) {
            root.left = insert(root.left, value);
        } 
        else if (value > root.data) {
            root.right = insert(root.right, value);
        }
        return root;
    }
    // FIND MINIMUM VALUE
    static Node findMin(Node root) {
        while (root.left != null) {
            root = root.left;
        }
        return root;
    }
    // DELETE operation
    static Node delete(Node root, int value) {
        if (root == null) {
            return null;
        }
        if (value < root.data) {
            root.left = delete(root.left, value);
        } 
        else if (value > root.data) {
            root.right = delete(root.right, value);
        } 
        else {

            // Case 1: No child
            if (root.left == null && root.right == null) {
                return null;
            }
            // Case 2: One child
            if (root.left == null) {
                return root.right;
            }
            if (root.right == null) {
                return root.left;
            }
            // Case 3: Two children
            Node temp = findMin(root.right);
            root.data = temp.data;
            root.right = delete(root.right, temp.data);
        }

        return root;
    }

    // INORDER TRAVERSAL
    static void inorder(Node root) {
        if (root != null) {
            inorder(root.left);
            System.out.print(root.data + " ");
            inorder(root.right);
        }
    }
    public static void main(String[] args) {

        root = insert(root, 50);
        root = insert(root, 30);
        root = insert(root, 70);
        root = insert(root, 20);
        root = insert(root, 40);
        root = insert(root, 60);
        root = insert(root, 80);
      
        System.out.println("Tree elements:");
        inorder(root);

        System.out.println("\nAfter deleting 30:");
        root = delete(root, 30);
        inorder(root);
    }
}
