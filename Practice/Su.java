import java.util.*;

public class Su {
    public static void main(String[] args) {
        int[] nums = {10, 5, 2, 7, 1, 6};
        int k = 15;

        int result = longestSubarrayWithSumK(nums, k);
        System.out.println("Longest Subarray Length with Sum " + k + ": " + result);
    }

    private static int longestSubarrayWithSumK(int[] nums, int k) {
        Map<Integer, Integer> prefix = new HashMap<>();
        int sum = 0;
        int maxLen = 0;

        for (int i=0; i<nums.length; i++) {
            sum += nums[i];

            if (sum == k) {
                maxLen = i+1;
            }

            if (prefix.containsKey(sum - k)) {
                maxLen = Math.max(maxLen, i - prefix.get(sum - k));
            }

            prefix.putIfAbsent(sum, i);
        }

        return maxLen;
    }
}