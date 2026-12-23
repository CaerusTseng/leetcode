"""
LeetCode 217. Contains Duplicate
Category: Arrays & Hashing
Time: O(n), Space: O(n)
"""
from typing import List


# 標準寫法（提前結束，實務效能較好）
class SolutionA:
    # 1: 建立一個空的 set 用來記錄已經看過的數字
    def containsDuplicate(self, nums: List[int]) -> bool:
        seen = set()
        # 2: 遍歷 nums 中的每一個數字 num
        for num in nums:
            # 3: 檢查 num 是否已經在 set 裡面
            if num in seen:
                # 如果是，直接回傳 True
                return True
            # 4: 如果否，num 加入 set
            seen.add(num)
        # 5: 迴圈結束還沒找到重複，回傳 False
        return False

# 一行解雖然簡潔，但它一定會把整個 nums 都轉成 set 才比較長度；
# 標準寫法只要在前面遇到重複就能立刻 return True 提早結束。
class SolutionB:
    def containsDuplicate(self, nums: List[int]) -> bool:
        return len(nums) != len(set(nums))


if __name__ == "__main__":
    sol = SolutionA()

    # Test case 1: 預期 True
    print(sol.containsDuplicate([1, 2, 3, 1]))

    # Test case 2: 預期 False
    print(sol.containsDuplicate([1, 2, 3, 4]))

    # Test case 3: 預期 True
    print(sol.containsDuplicate([1, 1, 1, 3, 3, 4, 3, 2, 4, 2]))
