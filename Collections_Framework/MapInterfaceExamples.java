package Collections_Framework;

import java.util.*;

public class MapInterfaceExamples {

    // Set Interface 3 implimantations are Hashmap, LinkedHashmap and Sortdemap or tree map
    // It is alwayas unique


    // Hashmap Implemantation
    // Unordered
    public static void HashmapExamples() {
        Map<Integer, String> mp = new HashMap<>();
        mp.put(3, "Aman");
        mp.put(1, "Rohan");
        mp.put(2, "Riya");
        System.out.println(mp);    // {1=Rohan, 2=Riya, 3=Aman}
        System.out.println(mp.get(2)); // Riya
        System.out.println(mp.containsKey(4)); // False
        System.out.println(mp.containsValue("Riya")); // True
        mp.putIfAbsent(1, "Priya"); 
        System.out.println(mp);   //{1=Rohan, 2=Riya, 3=Aman}
        mp.put(1, "Priya");   
        System.out.println(mp);   // Over write   {1=Rohan, 2=Priya, 3=Aman}
        System.out.println(mp.entrySet());   //{1=Rohan, 2=Priya, 3=Aman}
        System.out.println(mp.keySet());   // [1, 2, 3]
        System.out.println(mp.values());   // {Rohan, Riya, Aman}

        //Iterating over value in map
        for(var i : mp.values()) {
            System.out.println(i);   // {Rohan, Riya, Aman}
        }
        // Iterating over keys
        for(var i : mp.keySet()) {
            System.out.println(i);   // [1, 2, 3]
        }
        // Iterate over the key value mapping
        for(var i : mp.entrySet()) {
            System.out.println(i);   // {1=Rohan, 2=Priya, 3=Aman}
            System.out.println(i.getKey());  // [1, 2, 3]
            System.out.println(i.getValue());  // {Rohan, Riya, Aman}
        }

    }

    // LinkedHashmap implemantation
    // Insertion order preserve according to Insertion

    public static void LinkedHashmapExamples() {
        Map<Integer, String> mp = new LinkedHashMap<>();
        mp.put(3, "Aman");
        mp.put(1, "Rohan");
        mp.put(2, "Riya");
        System.out.println(mp);    // {1=Rohan, 2=Riya, 3=Aman}
        System.out.println(mp.get(2)); // Riya
        System.out.println(mp.containsKey(4)); // False
        System.out.println(mp.containsValue("Riya")); // True
        mp.putIfAbsent(1, "Priya"); 
        System.out.println(mp);   //{1=Rohan, 2=Riya, 3=Aman}
        mp.put(1, "Priya");   
        System.out.println(mp);   // Over write   {1=Rohan, 2=Priya, 3=Aman}
        System.out.println(mp.entrySet());   //{1=Rohan, 2=Priya, 3=Aman}
        System.out.println(mp.keySet());   // [1, 2, 3]
        System.out.println(mp.values());   // {Rohan, Riya, Aman}

        //Iterating over value in map
        for(var i : mp.values()) {
            System.out.println(i);   // {Rohan, Riya, Aman}
        }
        // Iterating over keys
        for(var i : mp.keySet()) {
            System.out.println(i);   // [1, 2, 3]
        }
        // Iterate over the key value mapping
        for(var i : mp.entrySet()) {
            System.out.println(i);   // {1=Rohan, 2=Priya, 3=Aman}
            System.out.println(i.getKey());  // [1, 2, 3]
            System.out.println(i.getValue());  // {Rohan, Riya, Aman}
        }

    }

    // Treemap implemantation
    // Insertion order preserve according to Key value in acsending order
    
    public static void TreemapExamples() {
        Map<Integer, String> mp = new TreeMap<>();
        mp.put(3, "Aman");
        mp.put(1, "Rohan");
        mp.put(2, "Riya");
        System.out.println(mp);    // {1=Rohan, 2=Riya, 3=Aman}
        System.out.println(mp.get(2)); // Riya
        System.out.println(mp.containsKey(4)); // False
        System.out.println(mp.containsValue("Riya")); // True
        mp.putIfAbsent(1, "Priya"); 
        System.out.println(mp);   //{1=Rohan, 2=Riya, 3=Aman}
        mp.put(1, "Priya");   
        System.out.println(mp);   // Over write   {1=Rohan, 2=Priya, 3=Aman}
        System.out.println(mp.entrySet());   //{1=Rohan, 2=Priya, 3=Aman}
        System.out.println(mp.keySet());   // [1, 2, 3]
        System.out.println(mp.values());   // {Rohan, Riya, Aman}

        //Iterating over value in map
        for(var i : mp.values()) {
            System.out.println(i);   // {Rohan, Riya, Aman}
        }
        // Iterating over keys
        for(var i : mp.keySet()) {
            System.out.println(i);   // [1, 2, 3]
        }
        // Iterate over the key value mapping
        for(var i : mp.entrySet()) {
            System.out.println(i);   // {1=Rohan, 2=Priya, 3=Aman}
            System.out.println(i.getKey());  // [1, 2, 3]
            System.out.println(i.getValue());  // {Rohan, Riya, Aman}
        }

    }


    public static void main(String[] args) {
        //HashmapExamples();
        //LinkedHashmapExamples();
        TreemapExamples();
    }
}
