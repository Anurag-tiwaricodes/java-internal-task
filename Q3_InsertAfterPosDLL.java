import java.util.Scanner;

public class Q3_InsertAfterPosDLL {

    static class Node {
        int data;
        Node prev;
        Node next;

        Node(int data) {
            this.data = data;
        }
    }

    static Node head = null;
    static Node tail = null;

    static void addLast(int val) {
        Node newNode = new Node(val);
        if (head == null) {
            head = newNode;
            tail = newNode;
        } else {
            newNode.prev = tail;
            tail.next = newNode;
            tail = newNode;
        }
    }

    static void insertAfterPosition(int x, int p) {
        Node curr = head;
        for (int i = 0; i < p && curr != null; i++) {
            curr = curr.next;
        }
        if (curr == null) {
            return;
        }

        Node newNode = new Node(x);
        newNode.prev = curr;
        newNode.next = curr.next;
        if (curr.next != null) {
            curr.next.prev = newNode;
        } else {
            tail = newNode;
        }
        curr.next = newNode;
    }

    static void printForward() {
        Node curr = head;
        while (curr != null) {
            System.out.print(curr.data);
            if (curr.next != null) {
                System.out.print(" ");
            }
            curr = curr.next;
        }
        System.out.println();
    }

    static void printBackward() {
        Node curr = tail;
        while (curr != null) {
            System.out.print(curr.data);
            if (curr.prev != null) {
                System.out.print(" ");
            }
            curr = curr.prev;
        }
        System.out.println();
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        if (!sc.hasNextInt()) {
            sc.close();
            return;
        }

        int n = sc.nextInt();
        for (int i = 0; i < n; i++) {
            addLast(sc.nextInt());
        }

        int x = sc.nextInt();
        int p = sc.nextInt();

        insertAfterPosition(x, p);
        printForward();
        printBackward();

        sc.close();
    }
}
