import java.util.Scanner;

public class Array {
    public static void main(String[] args) {
        try (Scanner sc = new Scanner(System.in)) {
            System.out.print("Please enter the size opf an array: ");
            int size = sc.nextInt();
            int[] arr = new int[size];       //alocate the memory place and create an array

            int i;
            //Input using loops
            for (i=0; i<arr.length; i++) {
                System.out.printf("Enter the %d th index value: ", i);
                arr[i] = sc.nextInt();
            }

            // Output using loops
            System.out.println("The array is: ");

            /* for(i=0; i<arr.length; i++) {
                System.out.print(arr[i] + " ");
             } */

            // Output with enhance loops
      /*  for(int num : arr) {
                System.out.print(num + " ");
            } */

            // Print without loop
            System.out.println(java.util.Arrays.toString(arr));
        }
    }
    }





// Array object are in heap
//Heap objects are not continous
// Dynamic memory allocation
// Array may not be continous