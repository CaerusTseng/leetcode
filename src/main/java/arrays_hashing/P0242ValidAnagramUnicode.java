package arrays_hashing;

import java.util.HashMap;
import java.util.Map;

/**
 * LeetCode 242. Valid Anagram
 * Approach: HashMap frequency counting (Supports Unicode)
 * Time: O(n), Space: O(k) where k is the number of unique characters
 */
public class P0242ValidAnagramUnicode {

	public boolean isAnagram(String s, String t) {
		if (s.length() != t.length()) {
			return false;
		}

		Map<Character, Integer> countMap = new HashMap<>();

		// 走訪 s 與 t，一樣使用 +1 與 -1 抵消
		for (int i = 0; i < s.length(); i++) {
			char charS = s.charAt(i);
			char charT = t.charAt(i);

			countMap.put(charS, countMap.getOrDefault(charS, 0) + 1);
			countMap.put(charT, countMap.getOrDefault(charT, 0) - 1);
		}

		// 檢查所有字元的最終計數是否都歸零
		for (int c : countMap.values()) {
			if (c != 0) {
				return false;
			}
		}

		return true;
	}

	public static void main(String[] args) {

		P0242ValidAnagramUnicode solution = new P0242ValidAnagramUnicode();

		// Test case 1: 預期 true
		System.out.println(solution.isAnagram("anagram", "nagaram"));

		// Test case 2: 預期 true (Unicode 中文測試)
		System.out.println(solution.isAnagram("台北美食", "食美北台"));

		// Test case 3: 預期 false
		System.out.println(solution.isAnagram("rat", "car"));
	}
}