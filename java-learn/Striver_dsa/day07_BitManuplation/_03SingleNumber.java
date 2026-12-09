import java.util.HashMap;
import java.util.Map;

public class _03SingleNumber {

    /*
     * QUESTION: Single Number.
     * Given a nonempty integer array where every element appears
     * exactly twice except one element, find that single element.
     *
     * Example: arr = {4, 1, 2, 1, 2}
     * Output: 4
     *
     * Brute force: Count the frequency of each number using HashMap.
     * The key whose frequency is 1 is the answer.
     *
     * Optimal: XOR all array elements using an accumulator.
     * XOR properties: x ^ x = 0, x ^ 0 = x.
     * XOR is associative and commutative, so pairs cancel out
     * regardless of their positions in the array.
     * Example: 4 ^ 1 ^ 2 ^ 1 ^ 2
     *        = 4 ^ (1 ^ 1) ^ (2 ^ 2)
     *        = 4 ^ 0 ^ 0 = 4
     */

    // APPROACH 1: Brute Force - HashMap
    // Time: O(N) expected, Space: O(N)
    public static int singleNumberBrute(int[] arr) {
        HashMap<Integer, Integer> map = new HashMap<>();

        // Store each number and its frequency
        for (int i = 0; i < arr.length; i++) {
            map.put(arr[i], map.getOrDefault(arr[i], 0) + 1);
        }

        // Traverse the map and find the key with frequency 1
        for (Map.Entry<Integer, Integer> entry : map.entrySet()) {
            if (entry.getValue() == 1) {
                return entry.getKey();
            }
        }

        // Unreachable for valid problem input
        throw new IllegalArgumentException("No single number found");
    }

    // APPROACH 2: Optimal - Bitwise XOR
    // Time: O(N), Space: O(1)
    public static int singleNumberOptimal(int[] arr) {
        int xor = 0;

        // XOR each element with the accumulated result
        for (int i = 0; i < arr.length; i++) {
            xor = xor ^ arr[i];
        }

        // All duplicate pairs cancel out, leaving the single number
        return xor;
    }

    public static void main(String[] args) {
        int[] arr = {4, 1, 2, 1, 2};

        System.out.println("Brute Force: " + singleNumberBrute(arr));
        System.out.println("Optimal Approach: " + singleNumberOptimal(arr));
    }
}
