package arrays.assigment_problems;

/** Finds the best contiguous sum with Kadane's one-pass algorithm. */
public class MaximumSubarray {
    public static int maxSubArray(int[] nums) {
        if (nums.length == 0) {
            throw new IllegalArgumentException("Array must not be empty");
        }
        int currentSum = nums[0];
        int maximumSum = nums[0];
        for (int index = 1; index < nums.length; index++) {
            currentSum = Math.max(nums[index], currentSum + nums[index]);
            maximumSum = Math.max(maximumSum, currentSum);
        }
        return maximumSum;
    }

    public static void main(String[] args) {
        System.out.println(maxSubArray(new int[]{-2, 1, -3, 4, -1, 2, 1, -5, 4}));
    }
}