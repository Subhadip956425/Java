package Stack;

public class ArrayImplemantation_Stack {
    public static class Stack {
        private int[] arr = new int[5];
        private int idx = 0;

        // Function for Push operation
        void push(int x) {
            if(isFull()) {
                System.out.println("Stack is full");
                return;
            }
            arr[idx] = x;
            idx++;
        }

        // Function for Peek operation
        int peek() {
            if(idx == 0) {
                System.out.println("Stack is empty!");
                return -1;
            }
            return arr[idx - 1];
        }

        // Function for Pop operation
        int pop() {
            if(idx == 0) {
                System.out.println("Stack is empty!");
                return -1;
            }
            
            int top = arr[idx - 1];
            arr[idx - 1] = 0;
            idx --;
            return top;
        }

        // Function for Display Stack
        void display() {
            for(int i=0; i<idx; i++) {
                System.out.print(arr[i] + " ");
            }
        }

        // Function for Size
        int size() {
            return idx;
        }

        // Function to check stack empty or not
        boolean isEmpty() {
            if(size() == 0) return true;
            else return false;
        }

        // Function to check stack empty or not
        boolean isFull() {
            if(idx == arr.length) return true;
            else return false;
        }

    }

    public static void main(String[] args) {
        Stack st = new Stack();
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
        System.out.println(st.isFull());
    }
}
