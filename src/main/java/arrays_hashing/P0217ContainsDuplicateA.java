package main.java.arrays_hashing;

import java.util.HashSet;
import java.util.Set;

/**
 * LeetCode 217. Contains Duplicate
 * Category: Arrays & Hashing
 * Time: O(n), Space: O(n)
 */
public class P0217ContainsDuplicateA {

    public boolean containsDuplicate(int[] nums) {
        // 1: 建立一個 HashSet 用來記錄已經看過的數字
        // 2: 遍歷 nums 陣列中的每一個數字 num
        // 3: 嘗試將 num 加入 Set；如果已經存在，直接回傳 true
        // (提示：Java 的 Set.add(x) 如果元素已存在會回傳 false)
        // 4: 如果整個陣列都走完還沒遇到重複，回傳 false
        Set<Integer> record = new HashSet<>();

        for (int num : nums) {
            if (!record.add(num)) {
                return true;
            }
        }
        return false;
    }

    public static void main(String[] args) {
        P0217ContainsDuplicateA solution = new P0217ContainsDuplicateA();

        // Test case 1: 預期 true
        System.out.println(solution.containsDuplicate(new int[]{1, 2, 3, 1}));

        // Test case 2: 預期 false
        System.out.println(solution.containsDuplicate(new int[]{1, 2, 3, 4}));

        // Test case 3: 預期 true
        System.out.println(solution.containsDuplicate(new int[]{1, 1, 1, 3, 3, 4, 3, 2, 4, 2}));
    }
}