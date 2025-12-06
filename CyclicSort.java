import java.util.Arrays;

public class CyclicSort {

    public static void cycleSort(int[] arr) {
        int n = arr.length;

        // Iterate through each element
        for (int i = 0; i < n - 1; ) {
            int correct = arr[i] - 1;  // Correct index for current element

            if (arr[i] != arr[correct]) {
                // Swap elements and continue iterating from the swapped position
                swap(arr, i, correct);
            } else {
                // Element is already in correct position, move to next
                i++;
            }
        }
    }

    private static void swap(int[] arr, int i, int j) {
        int temp = arr[i];
        arr[i] = arr[j];
        arr[j] = temp;
    }

    public static void main(String[] args) {
        int[] arr = {3, 1, 5, 4, 2};

        System.out.println("Unsorted array: " + Arrays.toString(arr));
        cycleSort(arr);
        System.out.println("Sorted array: " + Arrays.toString(arr));
    }
}
