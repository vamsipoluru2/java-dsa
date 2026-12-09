public class _02MinimumBitFlips {
    /*
     * QUESTION: Minimum bit flips to convert a number.
     * Given two integers start and goal, find the minimum number
     * of bits that must be flipped to convert start into goal.
     *
     * Example: start = 10, goal = 7
     * 10   = 1010
     *  7   = 0111
     * XOR  = 1101
     * Output: 3
     *
     * Why XOR? Equal bits produce 0 and different bits produce 1.
     * Each set bit in start ^ goal represents one required flip.
     */

    // Time: O(B), Space: O(1), where B = 32 for Java int
    public static int minBitFlips(int start, int goal) {
        // Identify all positions where the bits differ
        int ans = start ^ goal;
        int count = 0;

        // Traverse all 32 bit positions and count the set bits
        for (int i = 0; i < Integer.SIZE; i++) {
            if ((ans & (1 << i)) != 0) {
                count++;
            }
        }
        return count;
    }

    public static void main(String[] args) {
        int start = 10;
        int goal = 7;

        System.out.println("Start: " + start);
        System.out.println("Goal: " + goal);
        System.out.println("XOR: " + (start ^ goal));
        System.out.println("Minimum Bit Flips: " + minBitFlips(start, goal));
    }
}
