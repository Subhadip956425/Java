import java.util.ArrayList;
import java.util.Scanner;

public class Array_List {
    public static void main(String[] args) {
        try (Scanner sc = new Scanner(System.in)) {
            ArrayList<Integer> list = new ArrayList<>();

            int i;
            // Input
            for (i = 0; i < 5; i++) {
                list.add(sc.nextInt());
            }

            // Output
            for (i = 0; i < 5; i++) {
                System.out.println(list.get(i));    // pass index
            }
            System.out.println(list);
        }
    }
    
}
