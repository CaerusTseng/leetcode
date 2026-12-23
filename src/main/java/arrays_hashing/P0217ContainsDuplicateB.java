package main.java.arrays_hashing;

import java.util.Arrays;

/**
 * LeetCode 217. Contains Duplicate
 * Approach: Sorting (In-place)
 * Time: O(n log n), Space: O(1) (ignoring recursion stack of Dual-Pivot Quicksort)
 */
public class P0217ContainsDuplicateB {

    public boolean containsDuplicate(int[] nums) {
        // 1. 原地排序陣列
        Arrays.sort(nums);

        // 2. 比較相鄰元素（注意 i 停在 nums.length - 1，避免 IndexOutOfBounds）
        for (int i = 0; i < nums.length - 1; i++) {
            if (nums[i] == nums[i + 1]) {
                return true;
            }
        }
        return false;
    }

    public static void main(String[] args) {
        P0217ContainsDuplicateB solution = new P0217ContainsDuplicateB();

        // Test case 1: 預期 true
        System.out.println(solution.containsDuplicate(new int[]{1, 2, 3, 1}));

        // Test case 2: 預期 false
        System.out.println(solution.containsDuplicate(new int[]{1, 2, 3, 4}));

        // Test case 3: 預期 true
        System.out.println(solution.containsDuplicate(new int[]{1, 1, 1, 3, 3, 4, 3, 2, 4, 2}));
    }
}