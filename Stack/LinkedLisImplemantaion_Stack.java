package Stack;


public class LinkedLisImplemantaion_Stack {
    public static class Node {
        int val;
        Node next;
        Node(int val) {
            this.val = val;
        }
    }

    public static class LLStack {
        private Node head = null;
        private int size = 0;

        // Function for push operation
        void push(int x) {
            Node temp = new Node(x);
            temp.next = head;
            head = temp;
            size ++;
        }

        // Function for display
        void displayRec(Node h) {
            if (h == null) return;
            displayRec(h.next);
            System.out.print(h.val + " ");
        }
        void display() {
            displayRec(head);
        }

        // Function for display rev
        void displayREV() {
            Node temp = head;
            while (temp != null) {
                System.out.print(temp.val +" -> ");
                temp = temp.next;
            }
        }

        // Function for calculate Size
        int size() {
            return size;
        }

        // Function for Pop operation
        int pop() {
            if(head == null) {
                System.out.println("Stack is empty");
                return -1;
            }

            int x = head.val;
            head = head.next;
            return x;
        }

        // Function for return Peek
        int peek() {
            if(head == null) {
                System.out.println("stack is empty");
                return -1;
            }
            return head.val;
        }

        // Function to check Empty or not
        boolean isEmpty() {
            if(size == 0) return true;
            return false;
        }
    }

    public static void main(String[] args) {
        LLStack st = new LLStack();
        st.push(1);
        st.push(2);
        st.push(3);
        st.display();
        System.out.println();
        System.out.println(st.peek());
        st.pop();
        st.display();
        System.out.println(st.size());
        System.out.println(st.isEmpty());
    }
}
