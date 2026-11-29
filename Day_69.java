import java.util.*;
public class Main {
    static int size = 5;
    static int queue[] = new int[size];

    static int front = -1;
    static int rear = -1;

    // Insert one element
    static void enqueue(int value) {

        // Check queue full
        if ((rear + 1) % size == front) {
            System.out.println("Queue is full");
            return;
        }
        // First insertion
        if (front == -1) {
            front = rear = 0;
        }
        // Circular movement
        else {
            rear = (rear + 1) % size;
        }
        queue[rear] = value;

        System.out.println(value + " inserted");
    }
    // Insert multiple elements
    static void insertMultiple(Scanner sc) {

        System.out.print("How many elements? ");
        int n = sc.nextInt();

        for (int i = 0; i < n; i++) {

            System.out.print("Enter element: ");
            int value = sc.nextInt();

            enqueue(value);
        }
    }
    // Display queue
    static void display() {

        if (front == -1) {
            System.out.println("Queue is empty");
            return;
        }
        System.out.print("Circular Queue: ");
        int i = front;
        while (true) {

            System.out.print(queue[i] + " ");

            if (i == rear) {
                break;
            }

            i = (i + 1) % size;
        }
        System.out.println();
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Insert first element
        System.out.print("Enter first element: ");
        int a = sc.nextInt();
        enqueue(a);

        // Insert at rear
        System.out.print("Enter second element: ");
        int b = sc.nextInt();
        enqueue(b);

        // Insert multiple elements
        insertMultiple(sc);
        // Display
        display();
        sc.close();
    }
}
