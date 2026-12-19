package com.til.dsa.arrays;

import java.util.Arrays;

public class LargestAndSecondLargest {

    static void main() {
        System.out.println(Arrays.toString(findLargestAndSecondLargest(new int[]{-10, -3, -20, 10, -2, -15, 8})));
        System.out.println(Arrays.toString(findLargestAndSecondLargest(new int[]{5, 5, 5})));
        System.out.println(Arrays.toString(findLargestAndSecondLargest(new int[]{7})));
    }

    static Integer[] findLargestAndSecondLargest(int[] nums) {
        if (nums == null || nums.length == 0) {
            return null;
        }

        Integer largest = nums[0];
        Integer secondLargest = null;

        for (int i : nums) {
            if (i > largest) {
                secondLargest = largest;
                largest = i;
            } else if (i < largest && (secondLargest == null || i > secondLargest)) {
                secondLargest = i;
            }
        }

        return new Integer[]{largest, secondLargest};
    }

}
