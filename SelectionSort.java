public class SelectionSort {
    public static void main(String[] args) {

        int[] arr = {2, 5, 9, 7, 1};
        selection(arr);
        System.out.println(java.util.Arrays.toString(arr));
        

    }

    // Selection sort function
    static void selection (int[] arr) {
        int i;
        for (i = 0; i < arr.length; i++) {
            // Find the last element of the remaining array and swap the correct index
            int last = arr.length - i - 1;
            int maxIndex = getMaxIndex(arr, 0, last);
            swap(arr, maxIndex, last);
        }
    }

    // Function for swap element
    static void swap (int[] arr, int first, int second) {
        int temp = arr[first];
        arr[first] = arr[second];
        arr[second] = temp;
    }

    // Function for return max index
    static int getMaxIndex (int[] arr, int start, int end) {
        int max = start;
        int i;
        for (i = start; i <= end; i++) {
            if (arr[max] < arr[i]) {
                max = i;
            }
        }
        return max;
    }
    
}
