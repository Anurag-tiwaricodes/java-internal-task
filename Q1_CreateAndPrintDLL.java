import java.util.Scanner;

public class Q1_CreateAndPrintDLL {

    static class Node {
        int data;
        Node prev;
        Node next;

        Node(int data) {
            this.data = data;
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        if (!sc.hasNextInt()) {
            sc.close();
            return;
        }

        int n = sc.nextInt();
        Node head = null;
        Node tail = null;

        for (int i = 0; i < n; i++) {
            int val = sc.nextInt();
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

        printForward(head);
        printBackward(tail);

        sc.close();
    }

    static void printForward(Node head) {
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

    static void printBackward(Node tail) {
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
}
