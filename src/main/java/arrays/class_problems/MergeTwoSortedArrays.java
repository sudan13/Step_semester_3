package arrays.class_problems;

import java.util.Arrays;

/** Merges two sorted arrays by advancing the pointer with the smaller value. */
public class MergeTwoSortedArrays {
    public static int[] mergeSortedArrays(int[] arr1, int[] arr2) {
        int[] merged = new int[arr1.length + arr2.length];
        int first = 0;
        int second = 0;
        int mergedIndex = 0;
        while (first < arr1.length && second < arr2.length) {
            if (arr1[first] <= arr2[second]) {
                merged[mergedIndex++] = arr1[first++];
            } else {
                merged[mergedIndex++] = arr2[second++];
            }
        }
        while (first < arr1.length) {
            merged[mergedIndex++] = arr1[first++];
        }
        while (second < arr2.length) {
            merged[mergedIndex++] = arr2[second++];
        }
        return merged;
    }

    public static void main(String[] args) {
        System.out.println(Arrays.toString(mergeSortedArrays(
                new int[]{1, 3, 5}, new int[]{2, 4, 6})));
    }
}