public class BubbleSort {
    public static void main(String[] args) {
        int[] arr = {4,3,2,1};
        Bubble(arr);
        System.out.println(java.util.Arrays.toString(arr));
    }

    // Bubble sorting function

    static void Bubble (int[] arr) {
        boolean swaped;
        int i, j, temp;
        // Run steps n-1 times
        for (i = 0; i < arr.length; i++) {
            swaped = false;
            // for each step, max item will come at the last of the respactive index
            for (j = 1; j < arr.length - i; j++) {
                if (arr[j] < arr[j - 1]) {
                    // Swap if the item is smaller than the previous one
                    temp = arr[j];
                    arr[j] = arr[j-1];
                    arr[j-1] = temp;

                    swaped = true;
                }
            }

            // If you did not swap for a perticular values of i, it means the array is sorted hence stop the program
            if (!swaped) {
                break;
            }
        }
    }
}
