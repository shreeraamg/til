package com.til.dsa.arrays;

import java.util.Arrays;

public class RotateArray {

    static void main() {
        int[] a = {1, 2, 3, 4, 5, 6, 7};
        rotate(a, 3);
        System.out.println(Arrays.toString(a)); // [5, 6, 7, 1, 2, 3, 4]

        int[] b = {-1, -100, 3, 99};
        rotate(b, 2);
        System.out.println(Arrays.toString(b)); // [3, 99, -1, -100]

        int[] c = {1, 2};
        rotate(c, 5);
        System.out.println(Arrays.toString(c)); // [2, 1]

        int[] d = {1, 2, 3};
        rotate(d, 0);
        System.out.println(Arrays.toString(d)); // [1, 2, 3]
    }

    static void rotate(int[] nums, int k) {
        if (nums == null || nums.length <= 1) return;

        k %= nums.length;
        if (k == 0) return;

        reverse(nums, 0, nums.length - 1);
        reverse(nums, 0, k - 1);
        reverse(nums, k, nums.length - 1);
    }

    static void reverse(int[] nums, int start, int end) {
        while (start < end) {
            int temp = nums[start];
            nums[start] = nums[end];
            nums[end] = temp;
            start++;
            end--;
        }
    }
}