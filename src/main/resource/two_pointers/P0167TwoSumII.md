# LeetCode 167. Two Sum II - Input Array Is Sorted（兩數之和 II - 輸入有序陣列）

* **難度：** Medium
* **類別：** Two Pointers（雙指標）
* **核心觀念：** 排序陣列性質、左右雙指標夾擠（淘汰不可能組合）、1-indexed 索引轉換

## 1. 題目理解

給定一個**已經由小到大排序（Non-decreasing order）**的整數陣列 `numbers` 與一個目標值 `target`，請找出兩個相加等於 `target` 的數字，並回傳它們的索引。

* **重要限制與條件：**
  * 題目保證**恰好有一組唯一解**。
  * 同一個元素**不能重複使用兩次**。
  * 回傳的索引必須是 **1-indexed（從 1 開始算）**，即 `[index1 + 1, index2 + 1]`。
  * 演算法只能使用**常數額外空間 $O(1)$**。

**範例：**
* `numbers = [2, 7, 11, 15]`, `target = 9` $\rightarrow$ `[1, 2]`（`2 + 7 = 9`）
* `numbers = [2, 3, 4]`, `target = 6` $\rightarrow$ `[1, 3]`（`2 + 4 = 6`）
* `numbers = [-1, 0]`, `target = -1` $\rightarrow$ `[1, 2]`（`-1 + 0 = -1`）

---

## 2. 與 1. Two Sum 的完整比較

這兩題是經典的姐妹題，最大的差別在於**「輸入陣列有沒有排序」**，這直接決定了最佳資料結構與空間複雜度：

| 比較項目 | LeetCode 1. Two Sum | LeetCode 167. Two Sum II |
| :--- | :--- | :--- |
| **輸入陣列狀態** | **未排序** | **已排序（由小到大）** |
| **最佳解法** | `HashMap`（存值查補數） | **Two Pointers**（左右雙指標夾擠） |
| **時間複雜度** | $O(n)$ | $O(n)$ |
| **空間複雜度** | $O(n)$（需額外建立 HashMap） | **$O(1)$**（只需兩個指標變數） |
| **回傳索引格式** | 0-indexed（從 `0` 開始） | **1-indexed（從 `1` 開始）** |

> **面試決策原則：**
> * 陣列**沒排序** $\rightarrow$ 用 **HashMap**（空間換時間，避免先排序破壞原本的索引順序）。
> * 陣列**已排序** $\rightarrow$ 用 **Two Pointers**（利用單調性夾擠，把空間壓到 $O(1)$）。

---

## 3. 詳細解題思考過程（白話淘汰法）

利用「陣列已由小到大排序」的特性，把 `left` 放在最左邊（最小值），`right` 放在最右邊（最大值）。每次計算 `sum = numbers[left] + numbers[right]`，其實是在**淘汰絕對不可能的組合**：

1. **當 `sum == target`：**
   找到唯一解！立刻回傳 `[left + 1, right + 1]`。
2. **當 `sum > target`（總和太大）：**
   右邊的 `numbers[right]` 連跟目前**剩下的最小數** `numbers[left]` 相加都已經爆表了，跟其他更大的數相加只會更大。
   $\rightarrow$ **`right` 徹底出局，放心執行 `right--`**（換小一點的數）。
3. **當 `sum < target`（總和太小）：**
   左邊的 `numbers[left]` 連跟目前**剩下的最大數** `numbers[right]` 相加都還是太小，跟其他更小的數相加只會更小。
   $\rightarrow$ **`left` 徹底出局，放心執行 `left++`**（換大一點的數）。

因為每次淘汰的都是「絕對不可能成為答案」的數字，所以只要題目保證有解，夾擠過程**保證不會錯過正確答案**。

---

## 4. 常見踩雷點（實戰除錯紀錄）

### 踩雷 1：`while` 條件誤寫成比較「陣列值」而非「指標位置」
```java
// ❌ 錯誤寫法：比的是值，不是指標位置
while (numbers[left] < numbers[right])
```
* **會出什麼事？** 如果陣列包含重複數字（例如 `[0, 0, 3, 4], target = 0`），一開始 `numbers[0] < numbers[1]` 就是 `0 < 0`（`false`），迴圈根本不會執行。
* **正確寫法：**
```java
// ✅ 正確寫法：比較左右指標的位置，確保不重疊也不交錯
while (left < right)
```

### 踩雷 2：`left++` 與 `right--` 的移動方向寫反
```java
// ❌ 錯誤寫法：方向完全相反
if (sum < target) {
    right--; // 總和已經太小，還換更小的數
} else if (sum > target) {
    left++;  // 總和已經太大，還換更大的數
}
```
* **記憶口訣：** 陣列是由小到大排的（左小右大）：
  * **嫌太小（`sum < target`）$\rightarrow$ 往右找大數（`left++`）**
  * **嫌太大（`sum > target`）$\rightarrow$ 往左找小數（`right--`）**


---

## 5. Java 實作程式碼（修正後完整版）

* **時間複雜度：** $O(n)$
* **空間複雜度：** $O(1)$

```java
package two_pointers;

import java.util.Arrays;

/**
 * LeetCode 167. Two Sum II - Input Array Is Sorted
 * Category: Two Pointers
 * Time: O(n), Space: O(1)
 */
public class P0167TwoSumII {

    public int[] twoSum(int[] numbers, int target) {
        int left = 0, right = numbers.length - 1;

        while (left < right) {
            int sum = numbers[left] + numbers[right];

            if (sum < target) {
                left++;
            } else if (sum > target) {
                right--;
            } else {
                return new int[]{left + 1, right + 1};
            }
        }

        return new int[]{-1, -1};
    }

    public static void main(String[] args) {
        P0167TwoSumII solution = new P0167TwoSumII();

        System.out.println(Arrays.toString(solution.twoSum(new int[]{2, 7, 11, 15}, 9))); // [1, 2]
        System.out.println(Arrays.toString(solution.twoSum(new int[]{2, 3, 4}, 6)));      // [1, 3]
        System.out.println(Arrays.toString(solution.twoSum(new int[]{-1, 0}, -1)));       // [1, 2]
    }
}
```

---

## 6. Python 對照解答與語法筆記

```python
from typing import List


class Solution:
    def twoSum(self, numbers: List[int], target: int) -> List[int]:
        left, right = 0, len(numbers) - 1

        while left < right:
            current_sum = numbers[left] + numbers[right]

            if current_sum == target:
                return [left + 1, right + 1]
            elif current_sum < target:
                left += 1
            else:
                right -= 1

        return []
```

* **重點語法筆記：**
  * Python 中避免將變數命名為 `sum`，以免覆蓋內建函式 `sum()`，因此使用 `current_sum`。
  * `elif` 是 Python 的 `else if` 縮寫。
  * Python 沒有 `++` 與 `--`，需寫成 `left += 1` 與 `right -= 1`。

---

## 7. 延伸題型推薦

* **LeetCode 15. 3Sum（Medium）：** 先將陣列排序，固定第一個數字後，剩下的部分就是標準的 **Two Sum II** 左右雙指標夾擠（再加上去重邏輯）。
* **LeetCode 11. Container With Most Water（Medium）：** 同樣是左右雙指標，每次移動高度較短的那一邊。