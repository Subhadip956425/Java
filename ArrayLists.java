import java.util.*;
public class ArrayLists {

    public static void main(String[] args) {
        ArrayList<Integer> list = new ArrayList<Integer>();

        //Add element
        list.add(0);
        list.add(2);
        list.add(3);

        System.out.println(list);

        //get element
        int element = list.get(0);
        System.out.println(element);

        //Add element in between
        list.add(1, 5);
        System.out.println(list);

        //Set element
        list.set(0, 7);
        System.out.println(list);

        //Remove element
        list.remove(3);
        System.out.println(list);

        //Size
        int size = list.size();
        System.out.println(size);

        //Sorting
        Collections.sort(list);
    }
    
}
