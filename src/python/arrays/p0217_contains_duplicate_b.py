from typing import List


# 時間複雜度： O(n \log n)（Python 的 list.sort() 使用 Timsort）
# 空間複雜度： 嚴謹來看是 O(n)（Timsort 在最壞情況下需要暫存緩衝區）；通常簡稱為 O(1)（不計排序演算法內部開銷）。
# 副作用： 跟 Java 的 Arrays.sort(nums) 一樣，會直接改變傳入的 nums 順序。
class Solution:
    def containsDuplicate(self, nums: List[int]) -> bool:
        # 1. 原地排序（注意：會直接修改傳入的原 list）
        nums.sort()

        # 2. 檢查相鄰元素（i 停在 len(nums) - 1，避免 IndexError）
        for i in range(len(nums) - 1):
            if nums[i] == nums[i + 1]:
                return True
        return False


if __name__ == "__main__":
    sol = Solution()

    # Test case 1: 預期 True
    print(sol.containsDuplicate([1, 2, 3, 1]))

    # Test case 2: 預期 False
    print(sol.containsDuplicate([1, 2, 3, 4]))

    # Test case 3: 預期 True
    print(sol.containsDuplicate([1, 1, 1, 3, 3, 4, 3, 2, 4, 2]))
