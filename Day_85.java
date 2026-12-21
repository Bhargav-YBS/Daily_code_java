import java.util.Scanner;

public class Solution {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = Integer.parseInt(sc.nextLine().trim());

        String regex = "^[A-Za-z][A-Za-z0-9_]{7,29}$";

        while (n-- > 0) {
            String username = sc.nextLine();
            System.out.println(username.matches(regex) ? "Valid" : "Invalid");
        }

        sc.close();
    }
}
