public class InsertionSort {
    public static void main(String[] args) {
        int[] arr = {4, 5, 1, 2, 3};
        insertion(arr);
        System.out.println(java.util.Arrays.toString(arr));
        
    }

    // Insertion sort function
    static void insertion (int[] arr) {
        int i, j;
        for (i = 0; i < arr.length - 1; i++) {
            for (j = i+1; j > 0; j--) {
                if (arr[j] < arr[j-1]) {
                    swap(arr, j, j-1);
                } else {
                    break;
                }
            }
        }
    }

    // Function for swap element
    static void swap (int[] arr, int first, int second) {
        int temp = arr[first];
        arr[first] = arr[second];
        arr[second] = temp;
    }
}
