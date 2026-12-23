class SolutionA:
    def isPalindrome(self, s: str) -> bool:
        left, right = 0, len(s) - 1

        while left < right:
            # 跳過左邊非英數字元
            while left < right and not s[left].isalnum():
                left += 1
            # 跳過右邊非英數字元
            while left < right and not s[right].isalnum():
                right -= 1

            # 轉小寫後比對
            if s[left].lower() != s[right].lower():
                return False

            left += 1
            right -= 1

        return True

class SolutionB:
    def isPalindrome(self, s: str) -> bool:
        # 1. 產生只包含小寫英數字元的新字串
        cleaned = [c.lower() for c in s if c.isalnum()]
        # 2. 比較正序與反序是否完全相等
        return cleaned == cleaned[::-1]


# 重點語法筆記(SolutionA - 左右雙指標（最佳空間複雜度 $O(1)$）)：
# left, right = 0, len(s) - 1：Python 支援一行同時指派多個變數（Tuple unpacking）。
# s[left].isalnum()：判斷字元是否為英文字母或數字（對應 Java 的 Character.isLetterOrDigit()）。
# not：邏輯「非」，對應 Java 的 !。
# s[left].lower()：將字元轉小寫（對應 Java 的 Character.toLowerCase()）。
# Python 沒有 ++ 或 --，必須寫成 left += 1 與 right -= 1。

# 重點語法筆記(SolutionB - 清洗字串 + 切片反轉（Pythonic 寫法，空間 $O(n)$）)：
# [c.lower() for c in s if c.isalnum()]：List Comprehension（串列生成式），意思是用一行把 s 裡符合 isalnum() 的字元都轉小寫，收集進一個新 list 裡。
# cleaned[::-1]：Python 經典的切片（Slicing）反轉寫法，語法是 [起始:結束:步長]，步長 -1 代表從尾到頭倒著取。