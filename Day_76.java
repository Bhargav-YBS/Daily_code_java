import java.util.*;
public class Main {
    static void fourSum(int[] arr, int target) {
        Arrays.sort(arr);
        int n = arr.length;
        for (int i = 0; i < n - 3; i++) {

            // Skip duplicate first elements
            if (i > 0 && arr[i] == arr[i - 1]) {
                continue;
            }
            for (int j = i + 1; j < n - 2; j++) {

                // Skip duplicate second elements
                if (j > i + 1 && arr[j] == arr[j - 1]) {
                    continue;
                }
                int left = j + 1;
                int right = n - 1;
                while (left < right) {
                    long sum = (long) arr[i] + arr[j]
                             + arr[left] + arr[right];
                    if (sum == target) {
                        System.out.println(
                            arr[i] + " " + arr[j] + " "
                            + arr[left] + " " + arr[right]
                        );
                        left++;
                        right--;

                        // Skip duplicate left elements
                        while (left < right &&
                               arr[left] == arr[left - 1]) {
                            left++;
                        }

                        // Skip duplicate right elements
                        while (left < right &&
                               arr[right] == arr[right + 1]) {
                            right--;
                        }
                    }
                    else if (sum < target) {
                        left++;
                    }
                    else {
                        right--;
                    }
                }
            }
        }
    }

    public static void main(String[] args) {
        int[] arr = {1, 0, -1, 0, -2, 2};
        int target = 0;
        System.out.println("Quadruplets:");
        fourSum(arr, target);
    }
}
