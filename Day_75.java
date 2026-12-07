import java.util.*;
public class Main {
    static int threeSumClosest(int[] arr, int target) {
        Arrays.sort(arr);
        int closestSum = arr[0] + arr[1] + arr[2];
        for (int i = 0; i < arr.length - 2; i++) {
            int left = i + 1;
            int right = arr.length - 1;
            while (left < right) {
                int sum = arr[i] + arr[left] + arr[right];

                // Check whether current sum is closer
                if (Math.abs(target - sum) <
                    Math.abs(target - closestSum)) {
                    closestSum = sum;
                }
                // Exact target found
                if (sum == target) {
                    return sum;
                }
                // Move pointers
                else if (sum < target) {
                    left++;
                }
                else {
                    right--;
                }
            }
        }
        return closestSum;
    }
    public static void main(String[] args) {
        int[] arr = {-1, 2, 1, -4};
        int target = 1;
        int result = threeSumClosest(arr, target);
        System.out.println("Closest Sum: " + result);
    }
}
