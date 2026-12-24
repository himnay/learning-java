package com.org.interview;

// Q3.3 SetOfStacks: composed of several stacks, creates a new stack once previous exceeds capacity.
// push() and pop() should behave identically to a single stack.
// FOLLOW UP: Implement popAt(int index) to pop from a specific sub-stack.
public class Q16_SetOfStacks {

    static class SetOfStacks {
        private final int[][] stacks;
        private final int[] tops;
        private int currentStack;
        private final int subCapacity;
        private final int maxStacks;

        SetOfStacks(int subCapacity, int maxStacks) {
            this.subCapacity = subCapacity;
            this.maxStacks = maxStacks;
            stacks = new int[maxStacks][subCapacity];
            tops = new int[maxStacks];
            for (int i = 0; i < maxStacks; i++) tops[i] = -1;
            currentStack = 0;
        }

        void push(int val) {
            if (tops[currentStack] == subCapacity - 1) {
                if (currentStack == maxStacks - 1) throw new IllegalStateException("all sub-stacks are full");
                currentStack++;
            }
            stacks[currentStack][++tops[currentStack]] = val;
        }

        int pop() {
            requireNonEmpty();
            while (currentStack > 0 && tops[currentStack] == -1) currentStack--;
            return stacks[currentStack][tops[currentStack]--];
        }

        // FOLLOW UP: pop from a specific sub-stack
        int popAt(int idx) {
            if (idx < 0 || idx >= maxStacks || tops[idx] == -1) throw new IllegalArgumentException("nothing in sub-stack " + idx);
            return stacks[idx][tops[idx]--];
        }

        int peek() {
            requireNonEmpty();
            int s = currentStack;
            while (s > 0 && tops[s] == -1) s--;
            return stacks[s][tops[s]];
        }

        // popAt() can empty sub-stacks below currentStack, so every one of them is checked
        boolean isEmpty() {
            for (int i = 0; i <= currentStack; i++) {
                if (tops[i] != -1) return false;
            }
            return true;
        }

        private void requireNonEmpty() {
            if (isEmpty()) throw new IllegalStateException("stack is empty");
        }
    }

    public static void main(String[] args) {
        SetOfStacks ss = new SetOfStacks(100, 10);
        for (int i = 0; i < 301; i++) ss.push(i);
        System.out.println("Top: " + ss.peek());
        ss.popAt(0);
        System.out.println("After popAt(0), popped sub-stack 0 top. Main top: " + ss.peek());
        while (!ss.isEmpty()) ss.pop();
        System.out.println("Empty: " + ss.isEmpty());
    }
}
