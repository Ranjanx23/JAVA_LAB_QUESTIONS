import java.util.Scanner;

public class Q3 {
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
        int position = input.nextInt();
        Node current = head;
        for (int i = 0; i < position; i++) {
            current = current.next;
        }

        Node newNode = new Node(x);
        newNode.prev = current;
        newNode.next = current.next;
        if (current.next != null) {
            current.next.prev = newNode;
        } else {
            tail = newNode;
        }
        current.next = newNode;

        StringBuilder forward = new StringBuilder();
        current = head;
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
