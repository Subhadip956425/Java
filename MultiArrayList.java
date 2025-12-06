import java.util.ArrayList;
import java.util.Scanner;

public class MultiArrayList {
    public static void main(String[] args) {
        try (Scanner sc = new Scanner(System.in)) {
            ArrayList<ArrayList<Integer>> list = new ArrayList<>();

            int i;
            int j;
            //Initialization

            for ( i = 0; i < 3; i++) {
                list.add(new ArrayList<>());
            }

            // Add element

            for (i =0; i < 3; i++) {
                for (j = 0; j < 3; j++) {
                    list.get(i).add(sc.nextInt());
                }
            }
            System.out.println(list);
        }
    }
    
}
