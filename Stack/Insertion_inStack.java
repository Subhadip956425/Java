package Stack;

import java.util.*;

public class Insertion_inStack {
    public static void main(String[] args) {
        try (Scanner sc = new Scanner(System.in)) {
            System.out.println("Enter the number of elements: ");
            int x = sc.nextInt();
            System.out.println("Enter the elements: ");
            Stack<Integer> st = new Stack<>();
            for(int i=1; i<=x; i++) {
                int y = sc.nextInt();
                st.push(y);
            }
            System.out.println(st);
            
            System.out.println("Enter the index where to insert: ");
            int idx = sc.nextInt();
            System.out.println("Enter the value to insert: ");
            int data = sc.nextInt();

            Stack<Integer> gt = new Stack<>();
            while(st.size() > idx) {
                gt.push(st.pop());
                
            }
            st.push(data);
            
            while(gt.size() > 0) {
                st.push(gt.pop());
            }
            System.out.println(st);
        }

    }
}
