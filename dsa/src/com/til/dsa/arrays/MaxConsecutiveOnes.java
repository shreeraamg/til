package com.til.dsa.arrays;

public class MaxConsecutiveOnes {

    static void main() {
        System.out.println(findMaxConsecutiveOnes(new int[]{1, 1, 0, 1, 1, 1})); // 3
        System.out.println(findMaxConsecutiveOnes(new int[]{1, 0, 1, 1, 0, 1})); // 2
        System.out.println(findMaxConsecutiveOnes(new int[]{0, 0, 0}));          // 0
        System.out.println(findMaxConsecutiveOnes(new int[]{1, 1, 1, 1}));       // 4
    }

    static int findMaxConsecutiveOnes(int[] nums) {
        if (nums == null) return 0;

        int max = 0;
        int count = 0;

        for (int num : nums) {
            if (num == 1) {
                count++;
            } else {
                max = Math.max(max, count);
                count = 0;
            }
        }

        return Math.max(count, max);
    }
}