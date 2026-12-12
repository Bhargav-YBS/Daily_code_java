import java.util.*;
public class Main {
   public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Queue<String> waiting = new LinkedList<>();
        Queue<String> pending = new LinkedList<>();
        Queue<String> completed = new LinkedList<>();

        int choice;

        do {
            System.out.println("\n _____ RESTAURANT ORDER SYSTEM _____");
            System.out.println("1. Place your  Order");
            System.out.println("2. Preparing Order");
            System.out.println("3. Complete Order");
            System.out.println("4. Display All Orders");
            System.out.println("5. Exit");

            System.out.print("Enter choice: ");
            choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {

                case 1:
                    System.out.print("Enter food order: ");
                    String order = sc.nextLine();
                    waiting.add(order);
                    System.out.println("Order added to waiting list.");
                    break;

                case 2:
                    if (waiting.isEmpty()) {
                        System.out.println("No waiting orders.");
                    } else {
                        String preparing = waiting.remove();
                        pending.add(preparing);

                        System.out.println(preparing +
                                           " is now being prepared.");
                    }
                    break;

                case 3:
                    if (pending.isEmpty()) {
                        System.out.println("No pending orders.");
                    } else {
                        String done = pending.remove();
                        completed.add(done);

                        System.out.println(done +
                                           " completed successfully.");
                    }
                    break;

                case 4:
                    System.out.println("\nWaiting Orders: " + waiting);
                    System.out.println("Pending Orders: " + pending);
                    System.out.println("Completed Orders: " + completed);
                    break;

                case 5:
                    System.out.println("Exiting Restaurant System.");
                    break;

                default:
                    System.out.println("Invalid choice.");
            }
        } while (choice != 5);
        sc.close();
    }
}
