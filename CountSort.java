

public class CountSort {
    public static void main(String[] args) {
        int[] arr = {2, 5, 8, 4, 2, 1, 3, 6};
        StableCountSort(arr);
        display(arr);
    }

    // function for Count sort
    static void countSort(int [] arr)
    {
        // Find the largest element
        int max = findmax_number(arr);
        int[] count = new int[max+1];
        // Count every number frequency
        int i;
        for(i = 0 ; i < arr.length; i++) {
            count[arr[i]]++;
        }
        int k = 0;
        int j;
        for(i = 0; i < count.length; i++) {
            for(j = 0; j < count[i]; j++) {
                arr[k++] = i;
            }
        }
    }
    // Function for stable count sort
    static void StableCountSort(int[] arr) {
        int n = arr.length;
        int[] output = new int[n];
         // Find the largest element
        int max = findmax_number(arr);
        int[] count = new int[max+1];
        // Count every number frequency
        int i;
        for(i = 0 ; i < arr.length; i++) {
            count[arr[i]]++;
        }
        // Mae prefix sum array of count array
        for(i = 1;i < count.length; i++) {
            count[i] += count[i - 1];
        }
        // Find the index of each element in the original array and put it in output array
        for(i = n-1; i >= 0; i--) {
            int index = count[arr[i]] - 1;
            output[index] = arr[i];
            count[arr[i]]--;
        }

        // copy all elements of output
        for(i = 0; i < n; i++) {
            arr[i] = output[i];
        }
    }
    // Function for find max number element
    static int findmax_number(int[] arr)
    {
        int mx = arr[0];
        int i;
        for(i = 0; i < arr.length; i++) {
            if(arr[i] > mx) {
                mx = arr[i];
            }
        }
        return mx;
    }
    // Function for display element
    static void display(int[] arr)
    {
        for(int val : arr)
        {
            System.out.print(val + " ");
        }
    }
}
