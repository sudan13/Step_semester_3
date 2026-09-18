package arrays.class_problems;

import java.util.Arrays;

/** Checks every pair with nested loops and returns its two indices. */
public class TwoSum {
    public static int[] twoSum(int[] nums, int target) {
        for (int first = 0; first < nums.length - 1; first++) {
            for (int second = first + 1; second < nums.length; second++) {
                if (nums[first] + nums[second] == target) {
                    return new int[]{first, second};
                }
            }
        }
        return new int[0];
    }

    public static void main(String[] args) {
        System.out.println(Arrays.toString(twoSum(new int[]{2, 7, 11, 15}, 9)));
    }
}