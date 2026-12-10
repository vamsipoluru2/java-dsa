public class _06DivideTwoIntegers {
     // APPROACH 1: Brute Force - Repeated Addition
    // Time: O(Quotient), Space: O(1)
    public static int divideBrute(int dividend, int divisor) {

        if (divisor == 0) {
            throw new ArithmeticException("Division by zero");
        }

        // Handle integer overflow
        if (dividend == Integer.MIN_VALUE && divisor == -1) {
            return Integer.MAX_VALUE;
        }

        // Determine the sign of the answer
        boolean sign = true;

        if (dividend >= 0 && divisor < 0) {
            sign = false;
        } else if (dividend < 0 && divisor >= 0) {
            sign = false;
        }

        // Convert to long before taking absolute values
        long n = Math.abs((long) dividend);
        long d = Math.abs((long) divisor);

        long sum = 0;
        long count = 0;

        // Repeatedly add divisor until it exceeds dividend
        while (sum + d <= n) {
            count++;
            sum = sum + d;
        }

        // Return the answer with the appropriate sign
        return sign ? (int) count : (int) -count;
    }


    // APPROACH 2: Optimal - Bit Manipulation
    // Time: O(log^2 Q), Space: O(1)
    // Q = Quotient
    public static int divideOptimal(int dividend, int divisor) {

        if (divisor == 0) {
            throw new ArithmeticException("Division by zero");
        }

        // Edge case: Both numbers are equal
        if (dividend == divisor) {
            return 1;
        }

        // Determine the sign of the answer
        boolean sign = true;

        if (dividend >= 0 && divisor < 0) {
            sign = false;
        } else if (dividend < 0 && divisor >= 0) {
            sign = false;
        }

        // Use long to prevent integer overflow
        long n = Math.abs((long) dividend);
        long d = Math.abs((long) divisor);

        long ans = 0;

        while (n >= d) {

            int count = 0;

            // Find the largest power of 2 multiple
            // of divisor that fits inside dividend
            while (n >= (d << (count + 1))) {
                count++;
            }

            // Add the corresponding power of 2 to answer
            ans = ans + (1L << count);

            // Remove the largest possible multiple
            n = n - (d << count);
        }

        // Handle positive integer overflow
        if (ans == (1L << 31) && sign == true) {
            return Integer.MAX_VALUE;
        }

        // Handle the minimum negative integer
        if (ans == (1L << 31) && sign == false) {
            return Integer.MIN_VALUE;
        }

        // Return answer with the appropriate sign
        return sign ? (int) ans : (int) -ans;
    }


    public static void main(String[] args) {

        int dividend = 22;
        int divisor = 3;

        System.out.println("Dividend: " + dividend);
        System.out.println("Divisor: " + divisor);

        // Execute brute force approach
        System.out.println("Brute Force: " +
                divideBrute(dividend, divisor));

        // Execute optimal approach
        System.out.println("Optimal Approach: " +
                divideOptimal(dividend, divisor));

        // Test negative numbers
        System.out.println("Negative Case: " +
                divideOptimal(-22, 3));

        // Test overflow condition
        System.out.println("Overflow Case: " +
                divideOptimal(Integer.MIN_VALUE, -1));
    }
}
