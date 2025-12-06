public class LinearSearch_Array {
    public static void main(String[] args) {
        int[] nums = {12, 345, 2, 3, 7852};
        System.out.println(findNumbers(nums));
        
    }

    // Function to find how manny numbers in the given array

    static int findNumbers(int[] nums) {
        int count = 0;
        for(int num : nums) {
            if (even(num)) {
                count ++;
            }
        }
        return count;
    }

    // Function to check whether a number is contain even number or odd

    static boolean even(int num) {
        int numberOfDigits = findDigit(num);
        if (numberOfDigits % 2 == 0) {
            return true;
        }
        return false;
    }

    // Find how manny digit in the given number

    static int findDigit(int num) {
        int count  = 0;
        while (num > 0) {
            count ++;
            num /= 10;
        }
        return count;
    }
}