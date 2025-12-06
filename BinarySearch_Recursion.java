public class BinarySearch_Recursion {
    public static void main(String[] args) {
        int[] arr = {1, 5, 25, 58, 69, 80};
        int target = 25;
        System.out.println(search(arr, target, 0, arr.length - 1));
    }

    // Function for search
    static int search(int[] arr, int target, int s, int e) {

        if(s > e) {  // Element is not present in the array
            return -1;
        }

        // Find the middle element
        int m = s + (e - s) / 2;
        if(target == arr[m]) {  // When middle element is the target
            return m;
        }
        // If target present in theb left side
        if (target < arr[m]) {
            return search(arr, target, s, m-1);
        }
        // If target present in the right side
        return search(arr, target, m+1, e);
    }
    
}
