import java.util.ArrayList;
import java.util.List;

public class _07PowerSet {
    
    // Question: Generate all possible subsets of a given array
    // Example: arr = [1, 2, 3]
    // Output: [[], [1], [2], [1, 2], [3], [1, 3], [2, 3], [1, 2, 3]]

    // APPROACH: Bit Manipulation
    // Time: O(N * 2^N), Space: O(N * 2^N) including output
    public static List<List<Integer>> powerSet(int[] arr) {

        int n = arr.length;

        // Total number of possible subsets = 2^N
        int subsets = 1 << n;

        List<List<Integer>> ans = new ArrayList<>();

        // Generate every possible subset
        for (int num = 0; num < subsets; num++) {

            List<Integer> list = new ArrayList<>();

            // Traverse each bit position
            for (int i = 0; i < n; i++) {

                // If the ith bit is set, include the element
                if ((num & (1 << i)) != 0) {
                    list.add(arr[i]);
                }
            }

            // Add the generated subset to the main list
            ans.add(list);
        }

        return ans;
    }

    public static void main(String[] args) {

        int[] arr = {1, 2, 3};

        System.out.println("All Possible Subsets:");
        System.out.println(powerSet(arr));
    }
}
