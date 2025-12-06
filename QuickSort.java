public class QuickSort {
    public static void main(String[] args) {
        int[] arr = {1, 5, 8, 6, 7, 2, 6, 5, 2};
        System.out.println("Array before sorting");
        displayArray(arr);
        System.out.println();

        System.out.println("Array after sorting");
        quickSort(arr, 0, arr.length - 1);
        displayArray(arr);
    }

    // Function for quick sort
    static void quickSort(int[] arr, int start, int end)
    {
        if(start >= end) return; // When array contains one element or no element just return

        int pivot = partition(arr, start, end);

        quickSort(arr, start, pivot - 1);
        quickSort(arr, pivot + 1, end);
    }

    // Function for partition method
    static int partition(int[] arr, int start, int end)
    {
        int pivot = arr[start];

        // Count the number of element which are lesser or equal to pivot
        int count = 0, i;
        for(i = start+1; i <= end; i++) {
            if(pivot >= arr[i])
            count++;
        }
        int pivotIndex = start + count;
        swap(arr, start, pivotIndex);
        
        // Element lesser or equal left of pivotindex, greater -> Right side of pivotIndex
        int x = start, z = end;
        while(x < pivotIndex && z > pivotIndex) {
            while(arr[x] <= pivot) x++;
            while(arr[z] > pivot) z--;

            if(x < pivotIndex && z > pivotIndex) {
                swap(arr, x, z);
                x++;
                z--;
            }
        }
        return pivotIndex;
    }
    

    // Function for swap
    static void swap(int[] arr, int s, int e)
    {
        int temp = arr[s];
        arr[s] = arr[e];
        arr[e] = temp;
    }

    // Function for display element
    static void displayArray(int[] arr)
    {
        for( int val : arr)
        {
            System.out.print(val + " ");
        }
    }
}