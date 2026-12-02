public class Main {
    static class Node {
        int data;
        Node next;
        Node(int data) {
            this.data = data;
            this.next = null;
        }
    }
    static Node top = null;
    // Push operation
    static void push(int value) {
        Node newNode = new Node(value);
        newNode.next = top;
        top = newNode;
        System.out.println(value + " pushed");
    }
    // Peek operation
    static void peek() {
        if (top == null) {
            System.out.println("Stack is empty");
        } else {
            System.out.println("Top element: " + top.data);
        }
    }
    // Search operation
    static void search(int key) {
        Node temp = top;
        int position = 1;
        while (temp != null) {
            if (temp.data == key) {
                System.out.println(key + " found at position " + position);
                return;
            }
            temp = temp.next;
            position++;
        }
        System.out.println(key + " not found");
    }
    // Display operation
    static void display() {
        Node temp = top;
        System.out.print("Stack: ");
        while (temp != null) {
            System.out.print(temp.data + " ");
            temp = temp.next;
        }
        System.out.println();
    }
    public static void main(String[] args) {

        // Insert elements
        push(10);
        push(20);
        push(30);
         push(80);
         push(560);

        // Display stack
        display();

        // Peek operation
        peek();

        // Search operation
        search(20);
        search(50);
    }
}
