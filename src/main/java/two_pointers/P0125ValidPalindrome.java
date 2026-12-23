package two_pointers;

/**
 * LeetCode 125. Valid Palindrome
 * Category: Two Pointers
 * Time: O(n), Space: O(1)
 */
public class P0125ValidPalindrome {

    public boolean isPalindrome(String s) {
        // 1: 初始化左右指標 left = 0, right = s.length() - 1
        int left = 0, right = s.length() - 1;
        // 2: 當 left < right 時持續迴圈
        while (left < right) {
            // 3: 內層 while 迴圈：如果 left < right 且 s.charAt(left) 不是英數字元，left++
            // 跳過左側非字母或數字的字元
            // (提示：Character.isLetterOrDigit(char))
            while (left < right && !Character.isLetterOrDigit(s.charAt(left))) {
                left++;
            }
            // 4: 內層 while 迴圈：如果 left < right 且 s.charAt(right) 不是英數字元，right--
            // 跳過右側非字母或數字的字元
            // (提示：Character.isLetterOrDigit(char))
            while (left < right && !Character.isLetterOrDigit(s.charAt(right))) {
                right--;
            }
            // 5: 比較轉成小寫後的兩個字元 (Character.toLowerCase)
            // 如果不相等，直接回傳 false
            if (Character.toLowerCase(s.charAt(left)) != Character.toLowerCase(s.charAt(right))) {
                return false;
            }
            // 6: 比對成功後，兩邊指標同時往中間移動 (left++, right--)
            left++;
            right--;
        }

        // 7: 全部比對通過，回傳 true
        return true;
    }

    public static void main(String[] args) {
        P0125ValidPalindrome solution = new P0125ValidPalindrome();

        // Test case 1: 預期 true ("amanaplanacanalpanama")
        System.out.println(solution.isPalindrome("A man, a plan, a canal: Panama"));

        // Test case 2: 預期 false ("raceacar")
        System.out.println(solution.isPalindrome("race a car"));

        // Test case 3: 預期 true (空字串或純空白視為迴文)
        System.out.println(solution.isPalindrome(" "));
    }
}