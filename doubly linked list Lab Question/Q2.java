import java.util.Scanner;

public class Q2 {
    static class Node {
        int value;
        Node prev;
        Node next;

        Node(int value) {
            this.value = value;
        }
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int n = input.nextInt();
        Node head = null;
        Node tail = null;

        for (int i = 0; i < n; i++) {
            Node newNode = new Node(input.nextInt());
            if (head == null) {
                head = newNode;
                tail = newNode;
            } else {
                newNode.prev = tail;
                tail.next = newNode;
                tail = newNode;
            }
        }

        int x = input.nextInt();
        int y = input.nextInt();

        Node newHead = new Node(x);
        newHead.next = head;
        if (head != null) {
            head.prev = newHead;
        } else {
            tail = newHead;
        }
        head = newHead;

        Node newTail = new Node(y);
        newTail.prev = tail;
        if (tail != null) {
            tail.next = newTail;
        } else {
            head = newTail;
        }
        tail = newTail;

        StringBuilder forward = new StringBuilder();
        Node current = head;
        while (current != null) {
            if (forward.length() > 0) {
                forward.append(" ");
            }
            forward.append(current.value);
            current = current.next;
        }

        StringBuilder backward = new StringBuilder();
        current = tail;
        while (current != null) {
            if (backward.length() > 0) {
                backward.append(" ");
            }
            backward.append(current.value);
            current = current.prev;
        }

        System.out.println(forward);
        System.out.println(backward);
    }
}
