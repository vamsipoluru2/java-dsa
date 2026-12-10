import java.util.Arrays;
import java.util.HashMap;

public class _04SingleElement_2 {

    // APPROACH 1: Brute Force - Using HashMap
    // Time: O(N) expected, Space: O(N)
    public static int singleNumberBrute(int[] arr) {

        HashMap<Integer, Integer> map = new HashMap<>();

        // Store numbers and their frequencies
        for (int i = 0; i < arr.length; i++) {
            map.put(arr[i], map.getOrDefault(arr[i], 0) + 1);
        }

        // Find the number appearing only once
        for (int key : map.keySet()) {
            if (map.get(key) == 1) {
                return key;
            }
        }

        return -1;
    }


    // APPROACH 2: Bit Manipulation - Counting Set Bits  Time: O(32 * N), Space: O(1)
    public static int singleNumberBits(int[] arr) {

        int ans = 0;

        // Traverse all 32 bit positions
        for (int bitIndex = 0; bitIndex < 32; bitIndex++) {

            int count = 0;

            // Count set bits at the current bit position
            for (int i = 0; i < arr.length; i++) {
                if ((arr[i] & (1 << bitIndex)) != 0) {//We don't actually convert the number into a binary string. Java already stores integers in binary using 32 bits. We simply access individual bits using:
                    count++;
                }
            }

            // If count is not divisible by 3,
            // set that bit in the answer
            if (count % 3 == 1) {
                ans = ans | (1 << bitIndex);
            }
        }

        return ans;
    }


    // APPROACH 3: Better - Using Sorting
    // Time: O(N log N)
    public static int singleNumberSorting(int[] arr) {

        Arrays.sort(arr);

        // Compare elements in groups of three
        for (int i = 1; i < arr.length; i += 3) {

            if (arr[i] != arr[i - 1]) {
                return arr[i - 1];
            }
        }

        // If the single number is the last element
        return arr[arr.length - 1];
    }


    // APPROACH 4: Optimal - Using Bitwise Buckets
    // Time: O(N), Space: O(1)
    public static int singleNumberOptimal(int[] arr) {

        int ones = 0;
        int twos = 0;

        for (int i = 0; i < arr.length; i++) {

            // Add bits to ones if they are not present in twos
            ones = (ones ^ arr[i]) & ~twos;

            // Add bits to twos if they are not present in ones
            twos = (twos ^ arr[i]) & ~ones;
        }

        // Bits appearing three times are automatically cleared
        return ones;
    }


    public static void main(String[] args) {

        int[] arr = {5, 5, 5, 7, 8, 8, 8};

        System.out.println("Brute Force: " +
                singleNumberBrute(arr));

        System.out.println("Bit Counting: " +
                singleNumberBits(arr));

        System.out.println("Sorting Approach: " +
                singleNumberSorting(arr.clone()));

        System.out.println("Optimal Approach: " +
                singleNumberOptimal(arr));
    }
}