import java.util.Stack;
import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Stack<String> history = new Stack<>();

        // Visiting websites
        history.push("Google");
        history.push("YouTube");
        history.push("Instagram");
        history.push("GitHub");

        System.out.println("Browser History:");
        System.out.println(history);

        //  To Go back
        System.out.println("\nGoing Back...");
        history.pop();

        System.out.println("Current Page: " + history.peek());

        // Visiting another website
        System.out.print("\nEnter new website: ");
        String website = sc.nextLine();

        history.push(website);

        // Displaying updated history
        System.out.println("\nUpdated Browser History:");
        System.out.println(history);
        System.out.println("Current Page: " + history.peek());

        sc.close();
    }
}
