package Stack;

import java.util.*;

public class basics_of_stacks {

    // Function for display in reverse order using recursion
    public static void displayRevRecursion(Stack<Integer> st) {
        if (st.size() == 0) return;
        int top = st.pop();
        System.out.print(top + " ");
        displayRevRecursion(st);
        st.push(top);
    }
    // Function for display in same order using recursion
    public static void displayRecursion(Stack<Integer> st) {
        if (st.size() == 0) return;
        int top = st.pop();
        displayRecursion(st);
        System.out.print(top + " ");
        st.push(top);
    }
    public static void main(String[] args) {
        Stack<Integer> st = new Stack<>();
        System.out.println(st.isEmpty());
        st.push(5);
        st.push(4);
        st.push(3);
        st.push(2);
        st.push(1);
        System.out.println(st);
        System.out.println(st.peek());
        System.out.println(st.size());
        System.out.println(st.isEmpty());
        st.pop();
        System.out.println(st);
        System.out.println(st.pop());
        System.out.println(st.size());
        displayRecursion(st);
        System.out.println();
        displayRevRecursion(st);
    }
}
