from typing import List


class Solution:
  def twoSum(self, numbers: List[int], target: int) -> List[int]:
    left, right = 0, len(numbers) - 1

    while left < right:
      current_sum = numbers[left] + numbers[right]

      if current_sum == target:
        # 題目要求 1-indexed（從 1 開始算）
        return [left + 1, right + 1]
      elif current_sum < target:
        # 陣列已排序，總和太小就把左指標右移（換大一點的數）
        left += 1
      else:
        # 總和太大就把右指標左移（換小一點的數）
        right -= 1

    return []