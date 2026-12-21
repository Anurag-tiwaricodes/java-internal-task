import java.util.Scanner;
import java.util.Stack;

public class StackProblems {

    /*
     * Q1. Implement Stack Using an Array
     * Implement a stack using a fixed-size integer array (no built-in Stack class).
     * Operations: push x, pop (remove & print top, -1 if empty), peek (print top, -1 if empty).
     * Input: First line Q, followed by Q operations.
     * Output: Result of each pop and peek on a new line.
     */
    static class ArrayStack {
        int[] arr;
        int top;

        ArrayStack(int size) {
            arr = new int[size];
            top = -1;
        }

        boolean isEmpty() {
            return top == -1;
        }

        void push(int x) {
            if (top == arr.length - 1) {
                return;
            }
            arr[++top] = x;
        }

        int pop() {
            if (isEmpty()) {
                return -1;
            }
            return arr[top--];
        }

        int peek() {
            if (isEmpty()) {
                return -1;
            }
            return arr[top];
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        sc.close();
    }
}
