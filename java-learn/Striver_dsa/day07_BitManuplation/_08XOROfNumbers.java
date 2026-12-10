public class _08XOROfNumbers {
     // APPROACH 1: Brute Force - Using XOR
    // Time: O(N), Space: O(1)
    public static int xorBrute(int n) {

        int ans = 0;

        // XOR all numbers from 1 to N
        for (long i = 1; i <= n; i++) {
            ans = ans ^ (int) i;
        }

        return ans;
    }


    // APPROACH 2: Optimal - Pattern of Blocks of Four
    // Time: O(1), Space: O(1)
    public static int xorOptimal(int n) {

        // XOR pattern repeats after every four numbers
        if (n % 4 == 1) {
            return 1;
        } else if (n % 4 == 2) {
            return n + 1;
        } else if (n % 4 == 3) {
            return 0;
        } else {
            return n;
        }
    }


    public static void main(String[] args) {

        int n = 6;

        System.out.println("Brute Force: " + xorBrute(n));

        System.out.println("Optimal Approach: " + xorOptimal(n));
    }
}
