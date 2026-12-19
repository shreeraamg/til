package com.til.dsa.arrays;

import java.util.Arrays;

public class MoveZeroesToEnd {

    static void main() {
        int[] a = {0, 1, 0, 3, 12};
        moveZeroes(a);
        System.out.println(Arrays.toString(a)); // [1, 3, 12, 0, 0]

        int[] b = {0};
        moveZeroes(b);
        System.out.println(Arrays.toString(b)); // [0]

        int[] c = {1, 2, 3};
        moveZeroes(c);
        System.out.println(Arrays.toString(c)); // [1, 2, 3]

        int[] d = {0, 0, 1};
        moveZeroes(d);
        System.out.println(Arrays.toString(d)); // [1, 0, 0]
    }

    static void moveZeroes(int[] nums) {
        if (nums == null || nums.length <= 1) return;

        int writeIndex = 0;
        for (int i = 0; i < nums.length; i++) {
            if (nums[i] != 0) {
                if (i != writeIndex) {
                    int temp = nums[i];
                    nums[i] = nums[writeIndex];
                    nums[writeIndex] = temp;
                }
                writeIndex++;
            }
        }
    }
}