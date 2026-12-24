package com.org.interview;

// Q2.2 Implement an algorithm to find the Nth to last element of a singly linked list.
public class Q10_NthToLast {

    static class Node {
        int data;
        Node next;
        Node(int d) { data = d; }
    }

    static Node buildList(int... a) {
        Node head = null, tail = null;
        for (int v : a) {
            Node nd = new Node(v);
            if (head == null) { head = tail = nd; }
            else { tail.next = nd; tail = nd; }
        }
        return head;
    }

    // Two-pointer approach - O(n)
    public static Node findNthToLast(Node head, int n) {
        if (head == null || n < 1) return null;
        Node fast = head, slow = head;
        for (int i = 0; i < n; i++) {
            if (fast == null) return null; // list shorter than n
            fast = fast.next;
        }
        while (fast != null) {
            fast = fast.next;
            slow = slow.next;
        }
        return slow;
    }

    // Recursive approach: go to the end first, then count nodes on the way back.
    // O(n) time, but also O(n) call stack, so a very long list overflows it.
    public static Node findNthToLastRecursive(Node head, int n) {
        return findFromEnd(head, n, new int[]{0});
    }

    // seenFromEnd is an array so that every call shares the same counter
    private static Node findFromEnd(Node node, int n, int[] seenFromEnd) {
        if (node == null) return null;
        Node found = findFromEnd(node.next, n, seenFromEnd);
        seenFromEnd[0]++;
        return seenFromEnd[0] == n ? node : found;
    }

    public static void main(String[] args) {
        Node head = buildList(9, 2, 1, 6, 5, 4, 5, 7, 2, 1);
        Node p = findNthToLast(head, 6);
        System.out.println(p != null ? p.data : "list too short");

        Node result = findNthToLastRecursive(head, 6);
        System.out.println(result != null ? result.data : "list too short");
    }
}
