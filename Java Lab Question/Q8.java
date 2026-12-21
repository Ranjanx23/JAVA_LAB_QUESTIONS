import java.util.Scanner;

public class Q8 {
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

        Node left = head;
        Node right = tail;
        boolean isPalindrome = true;

        while (left != null && right != null && left != right && left.prev != right) {
            if (left.value != right.value) {
                isPalindrome = false;
                break;
            }
            left = left.next;
            right = right.prev;
        }

        if (isPalindrome) {
            System.out.println("Yes");
        } else {
            System.out.println("No");
        }
    }
}
