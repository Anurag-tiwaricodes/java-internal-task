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

    static void q1StackUsingArray(Scanner sc) {
        if (!sc.hasNextInt()) {
            return;
        }
        int q = sc.nextInt();
        ArrayStack st = new ArrayStack(Math.max(1000, q));

        for (int i = 0; i < q; i++) {
            String op = sc.next();
            if (op.equals("push")) {
                int x = sc.nextInt();
                st.push(x);
            } else if (op.equals("pop")) {
                System.out.println(st.pop());
            } else if (op.equals("peek")) {
                System.out.println(st.peek());
            }
        }
    }

    static String readLineSafe(Scanner sc) {
        return sc.hasNextLine() ? sc.nextLine() : "";
    }

    /*
     * Q2. Reverse a String Using a Stack
     * Take a string S as input, push every character onto a stack,
     * then pop them one by one to build and print the reversed string.
     */
    static void q2ReverseString(Scanner sc) {
        String s = readLineSafe(sc);
        Stack<Character> st = new Stack<>();

        for (int i = 0; i < s.length(); i++) {
            st.push(s.charAt(i));
        }

        StringBuilder rev = new StringBuilder();
        while (!st.isEmpty()) {
            rev.append(st.pop());
        }
        System.out.println(rev.toString());
    }

    /*
     * Q3. Valid Parentheses
     * Given a string S containing only '(', ')', '{', '}', '[' and ']',
     * check whether brackets are closed by the same type and in the right order.
     * Print true if valid, false otherwise.
     */
    static void q3ValidParentheses(Scanner sc) {
        String s = readLineSafe(sc);
        Stack<Character> st = new Stack<>();
        boolean isValid = true;

        for (int i = 0; i < s.length(); i++) {
            char ch = s.charAt(i);
            if (ch == '(' || ch == '{' || ch == '[') {
                st.push(ch);
            } else {
                if (st.isEmpty()) {
                    isValid = false;
                    break;
                }
                char top = st.pop();
                if ((ch == ')' && top != '(') ||
                    (ch == '}' && top != '{') ||
                    (ch == ']' && top != '[')) {
                    isValid = false;
                    break;
                }
            }
        }

        if (!st.isEmpty()) {
            isValid = false;
        }
        System.out.println(isValid);
    }

    /*
     * Q4. Remove All Adjacent Duplicates in a String
     * Given a lowercase string S, repeatedly remove two adjacent equal letters
     * in a single pass using a stack and print the remaining string.
     */
    static void q4RemoveDuplicates(Scanner sc) {
        String s = readLineSafe(sc);
        Stack<Character> st = new Stack<>();

        for (int i = 0; i < s.length(); i++) {
            char ch = s.charAt(i);
            if (!st.isEmpty() && st.peek() == ch) {
                st.pop();
            } else {
                st.push(ch);
            }
        }

        StringBuilder res = new StringBuilder();
        for (char c : st) {
            res.append(c);
        }
        System.out.println(res.toString());
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int choice;

        if (args.length > 0) {
            choice = Integer.parseInt(args[0]);
        } else {
            System.out.print("Enter question number (1-4): ");
            if (!sc.hasNextInt()) {
                sc.close();
                return;
            }
            choice = sc.nextInt();
            if (sc.hasNextLine()) {
                sc.nextLine();
            }
        }

        switch (choice) {
            case 1:
                q1StackUsingArray(sc);
                break;
            case 2:
                q2ReverseString(sc);
                break;
            case 3:
                q3ValidParentheses(sc);
                break;
            case 4:
                q4RemoveDuplicates(sc);
                break;
            default:
                System.out.println("Invalid choice");
        }
        sc.close();
    }
}
