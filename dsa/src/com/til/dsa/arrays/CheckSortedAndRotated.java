package com.til.dsa.arrays;

public class CheckSortedAndRotated {

    static void main() {
        System.out.println(check(new int[]{3, 4, 5, 1, 2})); // true
        System.out.println(check(new int[]{2, 1, 3, 4}));    // false
        System.out.println(check(new int[]{1, 2, 3}));       // true
        System.out.println(check(new int[]{2, 2, 2}));       // true
        System.out.println(check(new int[]{1}));             // true
        System.out.println(check(new int[]{6, 10, 6}));      // true
        System.out.println(check(new int[]{2, 1, 3, 1}));    // false
    }

    static boolean check(int[] nums) {
        int dips = 0;
        for (int i = 0; i < nums.length; i++) {
            if (nums[i] > nums[(i + 1) % nums.length]) dips++;
            if (dips >= 2) return false;
        }
        return true;
    }

}
