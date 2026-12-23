package main.java.arrays_hashing;


/**
 * LeetCode 242. Valid Anagram
 * Category: Arrays & Hashing
 * Time: O(n), Space: O(1) (若使用固定長度 26 的陣列)
 */
public class P0242ValidAnagram {

    public boolean isAnagram(String s, String t) {
        // TODO 1: 邊界檢查 - 如果兩個字串長度不同，絕對不可能是 Anagram，直接回傳 false

        // TODO 2: 建立計數器（提示：長度 26 的 int[] 陣列，或 HashMap<Character, Integer>）

        // TODO 3: 走訪字串，把 s 的每個字元次數 +1，t 的每個字元次數 -1
        // (小提示：s.charAt(i) - 'a' 可以把 'a'~'z' 對應到 0~25 的索引)

        // TODO 4: 檢查計數器是否全部歸零；只要有任何一個不是 0，回傳 false

        return true;
    }

    public static void main(String[] args) {
        P0242ValidAnagram solution = new P0242ValidAnagram();

        // Test case 1: 預期 true
        System.out.println(solution.isAnagram("anagram", "nagaram"));

        // Test case 2: 預期 false
        System.out.println(solution.isAnagram("rat", "car"));
    }
}
