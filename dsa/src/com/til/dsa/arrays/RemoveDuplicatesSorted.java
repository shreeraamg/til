package com.til.dsa.arrays;

import java.util.Arrays;

public class RemoveDuplicatesSorted {

    static void main() {
        int[] a = {1, 1, 2};
        int k1 = removeDuplicates(a);
        System.out.println("k=" + k1 + " -> " + Arrays.toString(Arrays.copyOf(a, k1))); // k=2 -> [1, 2]

        int[] b = {0, 0, 1, 1, 1, 2, 2, 3, 3, 4};
        int k2 = removeDuplicates(b);
        System.out.println("k=" + k2 + " -> " + Arrays.toString(Arrays.copyOf(b, k2))); // k=5 -> [0, 1, 2, 3, 4]

        int[] c = {1, 1, 1};
        int k3 = removeDuplicates(c);
        System.out.println("k=" + k3 + " -> " + Arrays.toString(Arrays.copyOf(c, k3))); // k=1 -> [1]

        int[] d = {5};
        int k4 = removeDuplicates(d);
        System.out.println("k=" + k4 + " -> " + Arrays.toString(Arrays.copyOf(d, k4))); // k=1 -> [5]
    }

    static int removeDuplicates(int[] nums) {
        if (nums == null || nums.length == 0) return 0;

        int count = 0;
        for (int i = 1; i < nums.length; i++) {
            if (nums[i] != nums[count]) {
                nums[++count] = nums[i];
            }
        }
        return count + 1;
    }

}
