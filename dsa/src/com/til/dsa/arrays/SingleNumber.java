package com.til.dsa.arrays;

public class SingleNumber {

    static void main() {
        System.out.println(singleNumber(new int[]{2, 2, 1}));       // 1
        System.out.println(singleNumber(new int[]{4, 1, 2, 1, 2})); // 4
        System.out.println(singleNumber(new int[]{1}));             // 1
    }

    static int singleNumber(int[] nums) {
        int result = 0;

        for (int num : nums) {
            result ^= num;
        }

        return result;
    }
}