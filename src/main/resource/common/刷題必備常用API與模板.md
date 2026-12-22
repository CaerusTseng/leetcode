# Java 與 Python 刷題必備常用 API 與模板

## 一、Java vs. Python 刷題優缺點速覽

| 比較維度 | Java | Python |
| :--- | :--- | :--- |
| **程式碼長度與速度** | 較囉唆（需宣告型別、`new` 物件），白板手寫較累 | 極短（接近偽代碼），手寫速度約為 Java 的 1/2～2/3 |
| **執行速度與 TLE 風險** | 執行速度快，較不易超時（TLE） | 解譯型語言較慢，但 LeetCode 對 Python 有較寬鬆的時限 |
| **強型別與除錯** | 編譯期即可抓出型別錯誤 | 動態型別，需留意變數覆蓋與 List 淺拷貝陷阱 |
| **內建資料結構** | 完整標準（`TreeMap`、`TreeSet` 為紅黑樹，處理區間極強） | `dict`/`list`/`heapq` 方便，但**缺乏內建 Balanced BST** |
| **整數溢位（Overflow）** | `int` 上限約 $2.1 \times 10^9$，需防溢位（改用 `long`） | 內建大整數，**完全不用擔心溢位** |

---

## 二、Java 必備常用 API 與模板

> **核心原則**：避開過時類別（如 `Stack`、`Vector`），善用 `ArrayDeque` 與 Lambda。

### 1. 必背集合與 API

* **陣列與排序**
  * `Arrays.sort(nums)`
  * 二維陣列依第 0 個元素排序：`Arrays.sort(intervals, (a, b) -> Integer.compare(a[0], b[0]))`
    * **避雷**：不要寫 `a[0] - b[0]`，遇到極端負數會整數溢位！
  * `Arrays.fill(dp, -1)`、`Arrays.copyOfRange(arr, from, to)`
* **雜湊表（`HashMap` / `HashSet`）**
  * 計數神器：`map.put(k, map.getOrDefault(k, 0) + 1);`
  * 圖論建鄰接表神器：`graph.computeIfAbsent(u, k -> new ArrayList<>()).add(v);`
* **堆疊與佇列（`ArrayDeque`）**
  * 當 **Stack** 用：`push(x)`、`pop()`、`peek()`
  * 當 **Queue** 用：`offer(x)`、`poll()`、`peek()`
* **優先佇列（`PriorityQueue`）**
  * 預設最小堆（Min-Heap）：`PriorityQueue<Integer> minHeap = new PriorityQueue<>();`
  * 最大堆（Max-Heap）：`PriorityQueue<Integer> maxHeap = new PriorityQueue<>((a, b) -> Integer.compare(b, a));`
* **有序字典 / 集合（`TreeMap` / `TreeSet`）**
  * 找 $\ge k$ 的最小值：`map.ceilingKey(k)`
  * 找 $\le k$ 的最大值：`map.floorKey(k)`
* **字串操作（`StringBuilder`）**
  * 迴圈內組字串務必用 `StringBuilder`（`append`、`reverse()`、`toString()`），避免用 `+`。

### 2. Java 常見高頻模板

```java
// 1. 二分搜尋（找第一個 >= target 的位置，防溢位寫法）
public int binarySearch(int[] nums, int target) {
    int left = 0, right = nums.length - 1;
    while (left <= right) {
        int mid = left + (right - left) / 2;
        if (nums[mid] >= target) {
            right = mid - 1;
        } else {
            left = mid + 1;
        }
    }
    return left; // 若全小於 target，回傳 nums.length
}

// 2. 圖/樹的標準 BFS（層序遍歷）
public void bfs(int start, Map<Integer, List<Integer>> graph) {
    Queue<Integer> queue = new ArrayDeque<>();
    Set<Integer> visited = new HashSet<>();
    queue.offer(start);
    visited.add(start);

    int step = 0;
    while (!queue.isEmpty()) {
        int size = queue.size(); // 鎖定當前層的節點數
        for (int i = 0; i < size; i++) {
            int curr = queue.poll();
            // 處理 curr...
            for (int next : graph.getOrDefault(curr, List.of())) {
                if (visited.add(next)) { // add 回傳 true 代表尚未拜訪過
                    queue.offer(next);
                }
            }
        }
        step++;
    }
}
```

---

## 三、Python 必備常用 API 與模板

> **核心原則**：熟記標準函式庫（`collections`、`heapq`、`bisect`、`functools`）。

### 1. 必背工具與 API

* **陣列與切片（`list`）**
  * 反轉：`nums[::-1]` 或原地反轉 `nums.reverse()`
  * 建立二維陣列：**務必用** `dp = [[0] * n for _ in range(m)]`
    * **避雷**：千萬別寫 `[[0] * n] * m`，改一格會整欄跟著變！
  * 自訂排序：`intervals.sort(key=lambda x: (x[0], -x[1]))`
* **計數與預設字典（`collections`）**
  * `Counter(s)`：一秒算出出現頻率，支援 `most_common(k)`。
  * `defaultdict(list)` / `defaultdict(int)`：省去判斷 `if key in dict`。
  * `deque`：當 Queue 用必備！使用 `append()`、`popleft()`（避免用 `list.pop(0)`，那是 $O(N)$）。
* **堆（`heapq`）**
  * 預設只有**最小堆**（Min-Heap）：`heapq.heappush(h, x)`、`heapq.heappop(h)`。
  * 需要**最大堆**時：塞入負數 `-x`，取出時再加負號。
* **二分搜尋（`bisect`）**
  * `bisect.bisect_left(nums, target)`：找第一個 $\ge$ `target` 的索引。
  * `bisect.bisect_right(nums, target)`：找第一個 $>$ `target` 的索引。
* **記憶化遞迴（`functools`）**
  * `@cache`：在 DP 遞迴函式上方加上，自動做 Top-down Memoization。
* **無限大 / 極小值**
  * `float('inf')`、`float('-inf')`（或 `math.inf`）。

### 2. Python 常見高頻模板

```python
from collections import deque, defaultdict
from functools import cache

# 1. 滑動視窗（Sliding Window 通用框架）
def sliding_window(s: str):
    left = 0
    window = defaultdict(int)
    ans = 0

    for right, ch in enumerate(s):
        window[ch] += 1  # 擴張右邊界

        # 當視窗不符合條件時，收縮左邊界
        while invalid_condition(window):
            window[s[left]] -= 1
            left += 1

        ans = max(ans, right - left + 1)
    return ans

# 2. Top-down DP（記憶化搜尋）
def solve_dp(nums):
    @cache
    def dfs(i, state):
        if i == len(nums):
            return 0
        # 轉移邏輯：選或不選
        return max(dfs(i + 1, state), dfs(i + 1, new_state))

    return dfs(0, initial_state)
```