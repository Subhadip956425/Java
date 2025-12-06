package LinkedList;

public class basic_LinkedList {
    // Function for display
    public static void Display(Node head) {
        Node temp = head;
        while(temp != null) {
            System.out.print(temp.data + " -> ");
            temp = temp.next;
        }
    }

    // Function for display reverse
    public static void DisplayReverse(Node head) {
        if (head == null) return;
        DisplayReverse(head.next);
        System.out.print(head.data + " -> ");
    }

    // Function for calculate leangth
    public static int leangth(Node head) {
        int count = 0;
        while(head != null) {
            count++;
            head = head.next;
        }
        return count;
    }

    public static class Node {
        int data; // Value
        Node next; // address of next node
        // Constructor
        Node(int data) {
            this.data = data;
        }
    }

    public static void main(String[] args) {
        Node a = new Node(1);
        Node b = new Node(2);
        Node c = new Node(3);
        Node d = new Node(4);
        Node e = new Node(5);

        a.next = b;
        b.next = c;
        c.next = d;
        d.next = e;

        Display(a);
        System.out.println();
        DisplayReverse(a);
        System.out.println();
        System.out.println(leangth(a));
    }
}
