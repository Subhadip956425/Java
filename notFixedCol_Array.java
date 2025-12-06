

public class notFixedCol_Array {
    public static void main(String[] args) {
        
        int[][] arr = {
            {1, 2, 3},
            {4, 5},
            {6, 7, 8, 9}
        };
        //int row, col;
        /*for (row = 0; row < arr.length; row++) {
            for (col = 0; col < arr[row].length; col++) {
                System.out.print(arr[row][col] + " ");
            }
            System.out.println();
        }*/
        for (int[] a : arr) {
            System.out.println(java.util.Arrays.toString(a));
        }
    }
    
}
