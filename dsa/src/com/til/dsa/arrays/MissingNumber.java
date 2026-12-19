package com.til.dsa.arrays;

public class MissingNumber {

    static void main() {
        System.out.println(missingNumber(new int[]{3, 0, 1}));                   // 2
        System.out.println(missingNumber(new int[]{0, 1}));                      // 2
        System.out.println(missingNumber(new int[]{9, 6, 4, 2, 3, 5, 7, 0, 1})); // 8
        System.out.println(missingNumber(new int[]{0}));                         // 1
    }

    static int missingNumber(int[] nums) {
        int actualSum = 0;
        for (int i : nums) {
            actualSum += i;
        }

        int expectedSum = nums.length * (nums.length + 1) / 2;

        return expectedSum - actualSum;
    }
}