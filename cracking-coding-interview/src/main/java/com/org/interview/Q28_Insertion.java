package com.org.interview;

// Q5.1 You have two 32-bit numbers N and M, and two bit positions i and j.
// Set all bits between i and j in N equal to M
// (M becomes a substring of N located at i and starting at j).
public class Q28_Insertion {

    public static int updateBits(int n, int m, int i, int j) {
        int allOnes = ~0;
        // Java shifts an int by (distance % 32), so allOnes << 32 is still all 1s. j = 31 needs its own case.
        int left = j == 31 ? 0 : allOnes << (j + 1); // 1s above position j
        int right = (1 << i) - 1;                    // 1s below position i
        int mask = left | right;                     // 0s from i to j: clears that part of n
        return (n & mask) | (m << i);
    }

    // The same result as Integer.toBinaryString, written out by hand
    public static String toBinaryString(int n) {
        char[] bits = new char[32];
        for (int i = 0; i < 32; i++) {
            bits[31 - i] = ((n >>> i) & 1) == 1 ? '1' : '0'; // bit 0 is the rightmost character
        }
        // trim leading zeros, but keep one digit for n = 0
        int start = 0;
        while (start < 31 && bits[start] == '0') start++;
        return new String(bits, start, 32 - start);
    }

    public static void main(String[] args) {
        int n = 1 << 10; // 10000000000
        int m = 21;      // 10101
        int ans = updateBits(n, m, 2, 6);
        System.out.println("N = " + toBinaryString(n));
        System.out.println("M = " + toBinaryString(m));
        System.out.println("Result = " + toBinaryString(ans)); // 10001010100
    }
}
