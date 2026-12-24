package two_pointers;

import java.util.Arrays;

/**
 * LeetCode 167. Two Sum II - Input Array Is Sorted Category: Two Pointers Time: O(n), Space: O(1)
 */
public class P0167TwoSumII {

	public int[] twoSum(int[] numbers, int target) {
		// 1: 初始化左右指標 left = 0, right = numbers.length - 1
		int left = 0, right = numbers.length - 1;
		// 2: 當 left < right 時持續迴圈(比較「指標」left < right，不是比較「值」)
		while (left < right) {
			// 3: 計算目前兩數總和 sum = numbers[left] + numbers[right]
			int sum = numbers[left] + numbers[right];
			// 4: 判斷 sum 與 target 的關係：
			//   - 如果 sum == target：回傳 new int[]{left + 1, right + 1} (注意題目要求 1-indexed)
			//   - 如果 sum < target：代表總和太小，移動哪個指標可以讓總和變大？
			//   - 如果 sum > target：代表總和太大，移動哪個指標可以讓總和變小？
			if (sum < target) {
				left++;
			} else if (sum > target) {
				right--;
			} else {
				return new int[]{left + 1, right + 1};
			}
		}
		// 5: 題目保證一定有解，若沒找到回傳空陣列或 new int[]{-1, -1}
		return new int[]{-1, -1};
	}

	public static void main(String[] args) {
		P0167TwoSumII solution = new P0167TwoSumII();

		// Test case 1: 預期 [1, 2] (2 + 7 = 9)
		System.out.println(Arrays.toString(solution.twoSum(new int[]{2, 7, 11, 15}, 9)));

		// Test case 2: 預期 [1, 3] (2 + 4 = 6)
		System.out.println(Arrays.toString(solution.twoSum(new int[]{2, 3, 4}, 6)));

		// Test case 3: 預期 [1, 2] (-1 + 0 = -1)
		System.out.println(Arrays.toString(solution.twoSum(new int[]{-1, 0}, -1)));
	}
}