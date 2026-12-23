package arrays_hashing;

/**
 * LeetCode 242. Valid Anagram
 * Approach: Fixed-size frequency array (a-z only)
 * Time: O(n), Space: O(1)
 */
public class P0242ValidAnagram {

	public boolean isAnagram(String s, String t) {
		// 1. 邊界檢查：長度不同直接回傳 false
		if (s.length() != t.length()) {
			return false;
		}

		// 2. 建立長度 26 的計數陣列
		int[] count = new int[26];

		// 3. 同時走訪 s 與 t，進行次數抵消
		for (int i = 0; i < s.length(); i++) {
			count[s.charAt(i) - 'a']++;
			count[t.charAt(i) - 'a']--;
		}

		// 4. 使用 enhanced for-each 檢查值是否全為 0（避免誤寫成檢查索引 i）
		for (int c : count) {
			if (c != 0) {
				return false;
			}
		}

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