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

    // PUSH oeration
    static void push(int value) {

        Node newNode = new Node(value);

        newNode.next = top;
        top = newNode;

        System.out.println(value + " pushed");
    }
    // POP operation
    static void pop() {

        if (top == null) {
            System.out.println("Stack is empty");
            return;
        }
        System.out.println("Popped: " + top.data);
        top = top.next;
    }

    // Display stack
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

        //PUSH operations
        push(10);
        push(20);
        push(39);
        push(78);
        push(94);
        display();

        // POP operations
        pop();
        pop();
        display();
    }
}
