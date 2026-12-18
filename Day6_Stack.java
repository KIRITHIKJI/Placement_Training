package placement;

import java.util.Arrays;

public class Day6_Stack {
    static int[] stack = new int[100];
    static int top = -1; // Tracks the top of the stack (-1 means empty)

    // Custom push method
    public static void push(int data) {
        if (top == stack.length - 1) {
            System.out.println("Stack Overflow");
            return;
        }
        top++;
        stack[top] = data;
    }

    // Custom pop method
    public static int pop() {
        if (top == -1) {
            System.out.println("Stack Underflow");
            return -1;
        }
        int poppedValue = stack[top];
        stack[top] = 0; // Optional: clears the visual value in the array
        top--;
        return poppedValue;
    }

    public static void main(String[] args) {
        push(10);
        push(20);

        // Prints only the active elements in the stack
        System.out.println(Arrays.toString(Arrays.copyOfRange(stack, 0, top + 1)));
    }
}
