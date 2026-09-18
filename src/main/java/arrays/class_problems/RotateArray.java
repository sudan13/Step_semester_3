package arrays.class_problems;

import java.util.Arrays;

/** Places each value at its right-rotated index using modulo arithmetic. */
public class RotateArray {
    public static int[] rotateArray(int[] nums, int k) {
        int[] rotated = new int[nums.length];
        if (nums.length == 0) {
            return rotated;
        }
        int shift = ((k % nums.length) + nums.length) % nums.length;
        for (int index = 0; index < nums.length; index++) {
            rotated[(index + shift) % nums.length] = nums[index];
        }
        return rotated;
    }

    public static void main(String[] args) {
        System.out.println(Arrays.toString(rotateArray(new int[]{1, 2, 3, 4, 5, 6, 7}, 3)));
    }
}