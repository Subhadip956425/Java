package Collections_Framework;

import java.util.*;

public class SetInterfaceExamples {
    // Set Interface 3 implimantations are Hashset, LinkedList Hashset and Sorted set or Treeset
    // Set has always unique eliments it has never any duplicate elements
    // Set always unordered
    // This algorithm use hash internally so that duplicate elments does not exist in this set

    // Hashset implenmantation

    // Time complexity O(1)

    public static void HashsetExamples() {
        HashSet<Integer> st = new HashSet<>();
        st.add(1);
        st.add(2);
        st.add(3);
        System.out.println(st);      // [1, 2, 3]
        st.add(1);
        st.add(1);
        st.add(3);
        st.add(2);
        System.out.println(st);    // [1, 2, 3]
        st.add(45);
        st.add(10);
        st.add(20);
        System.out.println(st);      // [1, 2, 3, 20, 10, 45]
        st.remove(3);
        System.out.println(st);      // [1, 2, 20, 10, 45]
        System.out.println(st.contains(45));    //  true
        System.out.println(st.size());            // 5
    }

    // Hashset implenmantation LinkedList + HashTable
    // In this case ordered of Insertion 
    public static void LinkedHashsetExamples() {
        LinkedHashSet<Integer> st = new LinkedHashSet<>();
        st.add(1);
        st.add(2);
        st.add(3);
        System.out.println(st);      // [1, 2, 3]
        st.add(1);
        st.add(1);
        st.add(3);
        st.add(2);
        System.out.println(st);    // [1, 2, 3]
        st.add(45);
        st.add(10);
        st.add(20);
        System.out.println(st);      // [1, 2, 3, 20, 10, 45]
        st.remove(3);
        System.out.println(st);      // [1, 2, 20, 10, 45]
        System.out.println(st.contains(45));    //  true
        System.out.println(st.size());            // 5
    }
    

    // Treeset implenmantation

    // It will always insert sorted order
    // It uses self-balancing Binary Search Tree
    // Red Black Tree

    // Time complexity O(log n)

    public static void TreesetExamples() {
        TreeSet<Integer> st = new TreeSet<>();
        st.add(1);
        st.add(2);
        st.add(3);
        System.out.println(st);      // [1, 2, 3]
        st.add(1);
        st.add(1);
        st.add(3);
        st.add(2);
        System.out.println(st);    // [1, 2, 3]
        st.add(45);
        st.add(10);
        st.add(20);
        System.out.println(st);      // [1, 2, 3, 20, 10, 45]
        st.remove(3);
        System.out.println(st);      // [1, 2, 20, 10, 45]
        System.out.println(st.contains(45));    //  true
        System.out.println(st.size());            // 5
    }
    
    

    public static void main(String[] args) {
        //HashsetExamples();
        //LinkedHashsetExamples();
        TreesetExamples();
    }

}

// HashSet is most efficient and TreeSet is list efficient With time complexity
