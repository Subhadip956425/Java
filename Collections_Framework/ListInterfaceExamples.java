package Collections_Framework;

import java.util.*;

public class ListInterfaceExamples {
    
    // Collection Interface are mainly three types List interface, Queue interface and set interface
    //  List Interface 3 implemantations are LinkedList, ArrayList and Stack
    
    
    //  ArrayList

    static void ArrayListExamples() {
        ArrayList<Integer> l1 = new ArrayList<>();
        l1.add(1);
        l1.add(2);
        l1.add(3);
        System.out.println(l1);    // 1, 2, 3
        System.out.println(l1.get(1));  // 2
        l1.set(1, 10); // modify at index 1
        System.out.println(l1); //1, 10, 3
        System.out.println(l1.contains(3));  //True
    }

    // LinkedList
    static void LinkedListExamples() {
        LinkedList<Integer> l1 = new LinkedList<>();
        l1.add(1);
        l1.add(2);
        l1.add(3);
        System.out.println(l1);    // 1, 2, 3
        System.out.println(l1.get(1));  // 2
        l1.set(1, 10); // modify at index 1
        System.out.println(l1); //1, 10, 3
        System.out.println(l1.contains(3));  //True
    }

    // Stack
    static void stackExample() {
        Stack<String> st = new Stack<>();

        st.push("Subha");
        st.push("Dip");
        st.push("Guchhait");
        System.out.println(st);          // [Subha, Dip, Guchhait]
        System.out.println(st.pop());    // Guchhait
        System.out.println(st.peek());   // Dip
        System.out.println(st.size());   // 2
        System.out.println(st.empty());  // false
    }

    public static void main(String[] args) {
        // ArrayListExamples();
        // LinkedListExamples();
        stackExample();
    }
}