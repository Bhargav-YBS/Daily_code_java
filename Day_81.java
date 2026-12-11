import java.util.*;
public class Main {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int marks[][] = new int[2][4];
        int total;
        double average;

        // Input marks
        for (int i = 0; i < 2; i++) {
            System.out.println("\nEnter marks for Student " + (i + 1));
            for (int j = 0; j < 4; j++) {
                System.out.print("Subject " + (j + 1) + ": ");
                marks[i][j] = sc.nextInt();
            }
        }
        // Display academic record
        System.out.println("\n_________ ACADEMIC MARKS RECORD _________");

        for (int i = 0; i < 2; i++) {
            total = 0;
            System.out.println("\nStudent " + (i + 1));
            for (int j = 0; j < 4; j++) {
                System.out.println("Subject " + (j + 1) +": " + marks[i][j]);
                total = total + marks[i][j];
            }
            average = total / 4.0;
            System.out.println("Total Marks: " + total);
            System.out.println("Average: " + average);
        }
        sc.close();
    }
}
