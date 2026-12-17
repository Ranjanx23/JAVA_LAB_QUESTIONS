import java.util.Scanner;

public class DoublyLinkedListLab {

    static class Node {
        int data;
        Node prev, next;
        Node(int d) { data = d; }
    }

    static class DLL {
        Node head, tail;

        void insertBegin(int x) {
            Node n = new Node(x);
            if (head == null) { head = tail = n; return; }
            n.next = head;
            head.prev = n;
            head = n;
        }

        void insertEnd(int x) {
            Node n = new Node(x);
            if (head == null) { head = tail = n; return; }
            tail.next = n;
            n.prev = tail;
            tail = n;
        }

        void insertAfter(int x, int p) {
            Node cur = head;
            for (int i = 0; i < p && cur != null; i++) cur = cur.next;
            if (p < 0 || cur == null) return;
            Node n = new Node(x), after = cur.next;
            n.prev = cur;
            n.next = after;
            cur.next = n;
            if (after != null) after.prev = n;
            else tail = n;
        }

        boolean isPalindrome() {
            Node l = head, r = tail;
            while (l != null && r != null && l != r && l.prev != r) {
                if (l.data != r.data) return false;
                l = l.next;
                r = r.prev;
            }
            return true;
        }

        void printForward() {
            for (Node c = head; c != null; c = c.next)
                System.out.print(c.data + (c.next != null ? " " : ""));
            System.out.println();
        }

        void printBackward() {
            for (Node c = tail; c != null; c = c.prev)
                System.out.print(c.data + (c.prev != null ? " " : ""));
            System.out.println();
        }
    }

    static DLL buildList(Scanner sc) {
        int n = sc.nextInt();
        DLL list = new DLL();
        for (int i = 0; i < n; i++) list.insertEnd(sc.nextInt());
        return list;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        while (true) {
            System.out.print("Question (1, 2, 3, 8 | 0 to exit): ");
            if (!sc.hasNextInt()) break;
            int choice = sc.nextInt();
            if (choice == 0) break;

            switch (choice) {
                case 1 -> {
                    DLL l = buildList(sc);
                    l.printForward();
                    l.printBackward();
                }
                case 2 -> {
                    DLL l = buildList(sc);
                    l.insertBegin(sc.nextInt());
                    l.insertEnd(sc.nextInt());
                    l.printForward();
                    l.printBackward();
                }
                case 3 -> {
                    DLL l = buildList(sc);
                    l.insertAfter(sc.nextInt(), sc.nextInt());
                    l.printForward();
                    l.printBackward();
                }
                case 8 -> {
                    DLL l = buildList(sc);
                    System.out.println(l.isPalindrome() ? "Yes" : "No");
                }
                default -> System.out.println("Invalid choice.");
            }
        }
        sc.close();
    }
}
