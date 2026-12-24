package com.org.interview;

// Q8.5 Implement an algorithm to print all valid combinations of n pairs of parentheses.
// Example: input 3 -> ((())), (()()), (())(), ()(()), ()()()
public class Q38_Parentheses {

    public static void printParentheses(int n) {
        printParentheses(n, n, new char[n * 2], 0);
    }

    // left and right are the brackets still to place. A ')' fits only while more ')' than '(' are left.
    private static void printParentheses(int left, int right, char[] buffer, int cnt) {
        if (left == 0 && right == 0) {
            System.out.println(new String(buffer, 0, cnt));
        } else {
            if (left > 0) {
                buffer[cnt] = '(';
                printParentheses(left - 1, right, buffer, cnt + 1);
            }
            if (right > left) {
                buffer[cnt] = ')';
                printParentheses(left, right - 1, buffer, cnt + 1);
            }
        }
    }

    public static void main(String[] args) {
        printParentheses(3);
    }
}
