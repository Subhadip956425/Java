package LinkedList;

import java.util.NoSuchElementException;

public class implemantation_Singly_LinkedList {
    public static class Node {
        int data; // Value
        Node next; // address of next node
        // Constructor
        Node(int data) {
            this.data = data;
        }
    }

    public static class LinkedList {
        Node head = null;
        Node tail = null;
        int size = 0;

        // Function for display
        public void display() {
            Node temp = head;
            while(temp != null) {
                System.out.print(temp.data + " -> ");
                temp = temp.next;
            }
            System.out.println();
        }

        // zfunction for size
        // int size() {
        //     Node temp = head;
        //     int count = 0;
        //     while(temp!=null) {
        //         count++;
        //         temp = temp.next;
        //     }
        //     return count;
        // }

        // Function for get Element
        int getElementByIndex(int idx) {
            if(idx<0 || idx>size) {
                System.out.println("Wrong Index!");
                return -1;
            }
            Node temp = head;
            for(int i=1; i<idx; i++) {
                temp = temp.next;
            }
            return temp.data;
        }

        // Function for Insert At End
        public void insertAtEnd(int val) {
            Node temp = new Node(val);
            if (head == null) {
                head = temp;
            } else {
                tail.next = temp;
            }
            tail = temp;
            size++;
        }

        // Function for Insert at begining 
        public void inserAtBegining(int val) {
            Node temp = new Node(val);
            if(head == null) {
                head = tail = temp;
            } else {
                temp.next = head;
                head = temp;
            }
            size++;
        }

        // Function for insert at specific index
        public void insertAtSpecificIndex(int idx, int val) {
            Node t = new Node(val);
            Node temp = head;
            if(idx == size) {
                insertAtEnd(val);
                return;
            } else if(idx == 0) {
                inserAtBegining(val);
                return;
            } else if(idx<0 || idx>size) {
                System.out.println("Wrong Index!");
            } 
            for(int i=1; i<idx-1; i++) {
                temp = temp.next;
            }
            t.next = temp.next;
            temp.next = t;
            size++;
        }

        // Function for delete At End
        public void deleteAtEnd() {
            if (head == null) {
                System.out.println("Delete unsuccessful! LinkedList is empty");
            } else if (head == tail) {
                head = null;
                tail = null;
            } else {
                Node temp = head;
                while (temp.next != tail) {
                    temp = temp.next;
                }
                temp.next = null; // <--- Fix: set next to null
                tail = temp;
            }
            size--; // decrement the size of the list
        }

        // Function for delete at begining
        public void deleteAtBeginning() {
            if (head == null) {
                throw new NoSuchElementException("List is empty!");
            }
            if (head == tail) {
                head = null;
                tail = null;
            } else {
                head = head.next;
            }
            size--; // decrement the size of the list
        }

        // Function for delete at specific index
        public void deleteAtSpecificIndex(int idx) {
            if (idx < 0 || idx >= size) {
                System.out.println("Wrong Index!");
                return;
            }
            if (idx == 0) {
                head = head.next;
                if (head == null) {
                    tail = null;
                }
            } else if (idx == size - 1) {
                deleteAtEnd();
            } else {
                Node temp = head;
                for (int i = 1; i < idx - 1; i++) {
                    temp = temp.next;
                }
                temp.next = temp.next.next;
            }
            size--; // decrement the size of the list
        }
    }
    

    

    public static void main(String[] args) {
        LinkedList l1 = new LinkedList();
        l1.insertAtEnd(1);
        l1.insertAtEnd(2);;
        l1.insertAtEnd(3);

        l1.inserAtBegining(0);

        l1.insertAtSpecificIndex(4, 5);
        l1.insertAtSpecificIndex(0, 7);

        l1.display();

        System.out.println(l1.tail.data);
        System.out.println(l1.head.data);

        System.out.println(l1.getElementByIndex(3));
        System.out.println(l1.getElementByIndex(10));

        System.out.println(l1.size);
    }
}
