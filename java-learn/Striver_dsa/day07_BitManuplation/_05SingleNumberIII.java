import java.util.HashMap;
import java.util.Arrays;

public class _05SingleNumberIII {

    // APPROACH 1: Brute Force - Using HashMap
    // Time: O(N) expected, Space: O(N)
    public static int[] singleNumberBrute(int[] arr) {

        HashMap<Integer, Integer> map = new HashMap<>();

        // Store elements and their frequencies
        for (int i = 0; i < arr.length; i++) {
            map.put(arr[i], map.getOrDefault(arr[i], 0) + 1);
        }

        int[] ans = new int[2];
        int index = 0;

        // Find the two numbers appearing only once
        for (int key : map.keySet()) {
            if (map.get(key) == 1) {
                ans[index++] = key;
            }
        }

        return ans;
    }


    // APPROACH 2: Optimal - Bitwise XOR and Buckets
    // Time: O(N), Space: O(1)
    public static int[] singleNumberOptimal(int[] arr) {

        long xor = 0;

        // Step 1: XOR all elements to eliminate duplicate pairs
        for (int i = 0; i < arr.length; i++) {
            xor = xor ^ arr[i];
        }

        // Step 2: Find the rightmost set bit of XOR
        long rightmost = (xor & (xor - 1)) ^ xor;

        // Step 3: Initialize two buckets
        int b1 = 0;
        int b2 = 0;

        // Step 4: Separate elements based on the rightmost set bit
        for (int i = 0; i < arr.length; i++) {

            if ((arr[i] & rightmost) != 0) {
                b1 = b1 ^ arr[i];
            } else {
                b2 = b2 ^ arr[i];
            }
        }

        // Both buckets contain the two unique numbers
        return new int[]{b1, b2};
    }


    public static void main(String[] args) {

        int[] arr = {1, 2, 1, 3, 2, 5};

        System.out.println("Original Array: " +
                Arrays.toString(arr));

        // Execute brute force approach
        System.out.println("Brute Force: " +
                Arrays.toString(singleNumberBrute(arr)));

        // Execute optimal approach
        System.out.println("Optimal Approach: " +
                Arrays.toString(singleNumberOptimal(arr)));
    }
}
