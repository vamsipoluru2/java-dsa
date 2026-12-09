/*
 * BIT MANIPULATION - README / DSA REVISION NOTES
 *
 * Bit manipulation operates directly on the binary representation of integers.
 * Uses: flags, permissions, bitmasks, networking and efficient DSA algorithms.
 *
 * 1. NUMBER SYSTEMS
 * Decimal uses base 10; binary uses base 2.
 * Decimal to binary: repeatedly divide by 2, collect remainders, reverse them.
 * Binary to decimal: multiply each bit by its positional power of 2 and sum.
 * Example: 13 = 1101 = 8 + 4 + 0 + 1.
 *
 * 2. COMPLEMENTS AND JAVA INTEGER REPRESENTATION
 * One's complement: flip every bit (0 -> 1, 1 -> 0).
 * Two's complement: flip every bit and add 1, within a fixed bit width.
 * Example (8-bit illustration): 5 = 00000101; ~5 = 11111010;
 * -5 = 11111011. Java int actually uses 32 bits, long uses 64 bits.
 * Signed Java byte, short, int and long use two's complement representation.
 * The highest bit indicates the sign; nonnegative values use ordinary binary.
 * For int, ~n = -n - 1 (Java's fixed-width arithmetic).
 *
 * 3. BITWISE OPERATORS
 * AND (&): 1 only when both bits are 1.
 * OR  (|): 1 when at least one bit is 1.
 * XOR (^): 1 when the two bits differ; x ^ x = 0, x ^ 0 = x.
 * NOT (~): flips all bits.
 * Left shift (<<): moves bits left, fills with zeros; may overflow.
 * Signed right shift (>>): moves bits right, repeats the sign bit.
 * Unsigned right shift (>>>): moves bits right, fills with zeros.
 * Checking odd/even: (n & 1) == 1 means odd, NOT n | 1.
 *
 * 4. COMMON BIT TRICKS (zero-based indexing from the right)
 * Mask for ith bit: 1 << i
 * Check:  (n & (1 << i)) != 0
 * Set:    n | (1 << i)
 * Clear:  n & ~(1 << i)
 * Toggle: n ^ (1 << i)
 * Remove rightmost set bit: n & (n - 1)
 * Power of two: n > 0 && (n & (n - 1)) == 0
 *
 * 5. COMPLEXITY CONVENTION
 * B = number of bits processed; S = number of set bits.
 * Java int has a fixed width of 32, so individual bit operations are O(1).
 * Conversion methods below use nonnegative signed int values (0..2^31-1).
 * Bit operations and the two bitwise counting methods also support negative ints.
 * Bit positions must be between 0 and 31 inclusive.
 *
 * Compile: javac _01BitManipulation.java
 * Run:     java _01BitManipulation
 */
public class _01BitManipulation {

    // 01. Decimal to binary - Division and remainder
    // Time: O(B), Space: O(B)
    public static String decimalToBinary(int n) {
        if (n < 0) throw new IllegalArgumentException("Use a nonnegative integer");
        if (n == 0) return "0";
        StringBuilder binary = new StringBuilder();
        while (n > 0) {
            binary.append(n % 2);
            n = n / 2;
        }
        // Remainders are collected from right to left
        return binary.reverse().toString();
    }

    // 02. Binary to decimal - Positional powers of 2
    // Time: O(B), Space: O(1)
    public static int binaryToDecimal(String binary) {
        if (binary == null || binary.isEmpty())
            throw new IllegalArgumentException("Binary string required");
        int decimal = 0;
        int power = 1;
        if (binary.length() > 31)
            throw new IllegalArgumentException("Maximum 31 binary digits");
        for (int i = binary.length() - 1; i >= 0; i--) {
            char bit = binary.charAt(i);
            if (bit != '0' && bit != '1')
                throw new IllegalArgumentException("Invalid binary digit");
            if (bit == '1') decimal += power;
            if (i > 0) power = power * 2;
        }
        return decimal;
    }

    // 03. One's and two's complement - Time: O(1), Space: O(1)
    public static int onesComplement(int n) {
        return ~n;
    }
    public static int twosComplement(int n) {
        return ~n + 1;
    }

    // 04. Swap two numbers using XOR - Time: O(1), auxiliary space: O(1)
    public static int[] swapNumbers(int a, int b) {
        a = a ^ b;
        b = a ^ b; // Original a
        a = a ^ b; // Original b
        // Java passes primitive arguments by value; return both swapped values
        return new int[]{a, b};
    }

    // Validate bit index (Java otherwise masks shift distances)
    private static void checkIndex(int i) {
        if (i < 0 || i >= 32)
            throw new IllegalArgumentException("Bit index must be 0 to 31");
    }

    // 05. Check whether ith bit is set - Time: O(1), Space: O(1)
    public static boolean checkIthBit(int n, int i) {
        checkIndex(i);
        return (n & (1 << i)) != 0;
    }

    // 06. Set ith bit - Time: O(1), Space: O(1)
    public static int setIthBit(int n, int i) {
        checkIndex(i);
        return n | (1 << i);
    }

    // 07. Clear ith bit - Time: O(1), Space: O(1)
    public static int clearIthBit(int n, int i) {
        checkIndex(i);
        return n & ~(1 << i);
    }

    // 08. Toggle ith bit - Time: O(1), Space: O(1)
    public static int toggleIthBit(int n, int i) {
        checkIndex(i);
        return n ^ (1 << i);
    }

    // 09. Remove rightmost set bit - Time: O(1), Space: O(1)
    public static int removeLastSetBit(int n) {
        return n & (n - 1);
    }

    // 10. Check power of two - Time: O(1), Space: O(1)
    public static boolean isPowerOfTwo(int n) {
        // Positive powers of two contain exactly one set bit
        return n > 0 && (n & (n - 1)) == 0;
    }

    // 11A. Count set bits - Brute force using division and modulo
    // Time: O(B), Space: O(1); nonnegative integers only
    public static int countSetBitsBrute(int n) {
        if (n < 0) throw new IllegalArgumentException("Use a nonnegative integer");
        int count = 0;
        while (n > 0) {
            if (n % 2 == 1) count++;
            n = n / 2;
        }
        return count;
    }

    // 11B. Count set bits - Better using AND and right shift
    // Time: O(B), Space: O(1)
    public static int countSetBitsBetter(int n) {
        int count = 0;
        while (n != 0) {
            // Check whether the rightmost bit is 1
            if ((n & 1) == 1) count++;
            // Unsigned right shift also handles negative integers
            n = n >>> 1;
        }
        return count;
    }

    // 11C. Count set bits - Brian Kernighan's algorithm
    // Time: O(S), Space: O(1); S = number of set bits
    public static int countSetBitsOptimal(int n) {
        int count = 0;
        while (n != 0) {
            // Remove exactly one set bit per iteration
            n = n & (n - 1);
            count++;
        }
        return count;
    }

    public static void main(String[] args) {
        int n = 13; // Binary: 1101
        int i = 1;  // Second bit from the right (zero-based)

        System.out.println("Decimal to Binary: " + decimalToBinary(n));
        System.out.println("Binary to Decimal: " + binaryToDecimal("1101"));
        System.out.println("One's Complement of 5: " + onesComplement(5));
        System.out.println("Two's Complement of 5: " + twosComplement(5));

        int[] swapped = swapNumbers(5, 7);
        System.out.println("After XOR Swap: a = " + swapped[0] + ", b = " + swapped[1]);

        System.out.println("Is ith Bit Set: " + checkIthBit(n, i));
        System.out.println("Set ith Bit: " + setIthBit(n, i));
        System.out.println("Clear ith Bit (i = 2): " + clearIthBit(n, 2));
        System.out.println("Toggle ith Bit: " + toggleIthBit(n, i));
        System.out.println("Remove Rightmost Set Bit: " + removeLastSetBit(n));
        System.out.println("Is 16 Power of Two: " + isPowerOfTwo(16));
        System.out.println("Is 13 Power of Two: " + isPowerOfTwo(n));

        System.out.println("Count Set Bits - Brute: " + countSetBitsBrute(n));
        System.out.println("Count Set Bits - Better: " + countSetBitsBetter(n));
        System.out.println("Count Set Bits - Optimal: " + countSetBitsOptimal(n));
    }
}
