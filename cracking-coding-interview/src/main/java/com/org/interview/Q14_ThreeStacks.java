package com.org.interview;

// Q3.1 Describe how you could use a single array to implement three stacks.
public class Q14_ThreeStacks {

    // Approach 1: Fixed division - each stack gets equal partition
    static class ThreeStacksFixed {
        private final int[] buf;
        private final int[] top;
        private final int size;

        ThreeStacksFixed(int sizePerStack) {
            this.size = sizePerStack;
            buf = new int[size * 3];
            top = new int[]{-1, -1, -1};
        }

        void push(int stackNum, int val) {
            // without this check a full stack silently writes into the next stack's partition
            if (top[stackNum] + 1 == size) throw new IllegalStateException("stack " + stackNum + " is full");
            buf[stackNum * size + top[stackNum] + 1] = val;
            top[stackNum]++;
        }

        void pop(int stackNum) { requireNonEmpty(stackNum); top[stackNum]--; }

        int peek(int stackNum) { requireNonEmpty(stackNum); return buf[stackNum * size + top[stackNum]]; }

        boolean isEmpty(int stackNum) { return top[stackNum] == -1; }

        // an empty stack would otherwise read the last slot of the partition before it
        private void requireNonEmpty(int stackNum) {
            if (isEmpty(stackNum)) throw new IllegalStateException("stack " + stackNum + " is empty");
        }
    }

    // Approach 2: Flexible space - each entry remembers the index of the one below it, so the three
    // stacks can grow through each other. Simplification: slots of popped entries are not reused,
    // so the array is full after totalSize pushes. Reusing them would need a list of free slots.
    static class ThreeStacksFlexible {
        private static class Entry {
            int val, prevIdx;
            Entry(int v, int p) { val = v; prevIdx = p; }
        }

        private final Entry[] buf;
        private final int[] top;
        private int cur;

        ThreeStacksFlexible(int totalSize) {
            buf = new Entry[totalSize];
            top = new int[]{-1, -1, -1};
            cur = 0;
        }

        void push(int stackNum, int val) {
            if (cur == buf.length) throw new IllegalStateException("no space left");
            buf[cur] = new Entry(val, top[stackNum]);
            top[stackNum] = cur++;
        }

        void pop(int stackNum) { requireNonEmpty(stackNum); top[stackNum] = buf[top[stackNum]].prevIdx; }

        int peek(int stackNum) { requireNonEmpty(stackNum); return buf[top[stackNum]].val; }

        boolean isEmpty(int stackNum) { return top[stackNum] == -1; }

        private void requireNonEmpty(int stackNum) {
            if (isEmpty(stackNum)) throw new IllegalStateException("stack " + stackNum + " is empty");
        }
    }

    public static void main(String[] args) {
        ThreeStacksFlexible mystack = new ThreeStacksFlexible(900);
        for (int i = 0; i < 10; i++) mystack.push(0, i);
        for (int i = 0; i < 20; i++) mystack.push(1, i);
        for (int i = 0; i < 110; i++) mystack.push(2, i);

        for (int i = 0; i < 3; i++) System.out.print(mystack.peek(i) + " ");
        System.out.println();

        for (int i = 0; i < 3; i++) { mystack.pop(i); System.out.print(mystack.peek(i) + " "); }
        System.out.println();

        mystack.push(0, 111); mystack.push(1, 222); mystack.push(2, 333);
        for (int i = 0; i < 3; i++) System.out.print(mystack.peek(i) + " ");
        System.out.println();
    }
}
