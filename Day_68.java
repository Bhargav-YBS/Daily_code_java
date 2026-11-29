import java.util.*;
public class Main {
    static int size = 5;
    static int deque[] = new int[size];
    static int front = -1;
    static int rear = -1;
    static void insertRear(int value) {
        if ((front == 0 && rear == size - 1) ||
            (front == rear + 1)) {
            System.out.println("Deque is full");
            return;
        }
        if (front == -1) {
            front = rear = 0;
        }
        else if (rear == size - 1) {
            rear = 0;
        }
        else {
            rear++;
        }

        deque[rear] = value;
    }
    static void deleteFront() {
        if (front == -1) {
            System.out.println("Deque is empty");
            return;
        }
        System.out.println("Deleted from front: " + deque[front]);
        if (front == rear) {
            front = rear = -1;
        }
        else if (front == size - 1) {
            front = 0;
        }
        else {
            front++;
        }
    }
    static void deleteRear() {
        if (front == -1) {
            System.out.println("Deque is empty");
            return;
        }
        System.out.println("Deleted from rear: " + deque[rear]);
        if (front == rear) {
            front = rear = -1;
        }
        else if (rear == 0) {
            rear = size - 1;
        }
        else {
            rear--;
        }
    }
    static void display() {

        if (front == -1) {
            System.out.println("Deque is empty");
            return;
        }
        System.out.print("Deque elements: ");
        int i = front;
        while (true) {
            System.out.print(deque[i] + " ");
            if (i == rear) {
                break;
            }
            i = (i + 1) % size;
        }
        System.out.println();
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter number of elements (maximum 5): ");
        int n = sc.nextInt();
        if (n < 0 || n > size) {
            System.out.println("Invalid size");
            sc.close();
            return;
        }
        for (int i = 0; i < n; i++) {
            System.out.print("Enter element: ");
            int value = sc.nextInt();
            insertRear(value);
        }
        System.out.println("\nOriginal Deque:");
        display();
        deleteFront();
        System.out.println("\nAfter deleting front:");
        display();
        deleteRear();
        System.out.println("\nAfter deleting rear:");
        display();
        sc.close();
    }
}
