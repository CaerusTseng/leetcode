# LeetCode 242. Valid Anagram（有效的字母異位詞）

* **難度：** Easy

* **類別：** Arrays & Hashing（陣列與雜湊）

* **核心觀念：** 字元頻率統計（Frequency Counting）、ASCII 偏移量、時間與空間複雜度權衡

## 1. 題目理解

給定兩個字串 `s` 與 `t`，判斷 `t` 是否為 `s` 的 **Anagram（字母異位詞）**。

* **Anagram 的定義：** 兩個字串由**完全相同的字元**組成，且每個字元**出現的次數完全相同**，只是排列順序可以不同。

* **限制條件：** 題目預設 `s` 與 `t` 只包含小寫英文字母 `a`–`z`。

**範例：**

* `s = "anagram"`, `t = "nagaram"` $\rightarrow$ `true`

* `s = "rat"`, `t = "car"` $\rightarrow$ `false`

## 2. 詳細解題思考過程

看到這類「比對兩組資料的元素與次數是否相同」的題目，可以照以下步驟思考：

### 步驟一：先做最便宜的邊界檢查（Early Return）

如果兩個字串的長度根本不一樣（`s.length() != t.length()`），那絕對不可能是 Anagram。直接回傳 `false`，連記憶體都不用配置。

### 步驟二：思考怎麼「記錄次數」（置物櫃放球與拿球比喻）

想像有一個放了 **26 個小格子** 的置物櫃，每個格子上分別貼著 `a` 到 `z` 的標籤，一開始每個格子裡都是空的（數字是 `0`）。

* **笨一點但最直覺的做法（兩份清單）：**
  拿兩張白紙，第一張把 `s` 的每個字母出現幾次數清楚（例如 `"anagram"` $\rightarrow$ `a` 有 3 個、`g` 有 1 個、`m` 有 1 個、`n` 有 1 個、`r` 有 1 個），第二張把 `t` 的每個字母出現幾次也數清楚，最後兩張紙並排一個一個對答案。

* **更聰明的做法（抵消法＝同一個置物櫃放球與拿球）：**
  其實根本不用兩張紙，只要**同一個 26 格置物櫃**（一開始裡面都是 `0`）就夠了：
  * **看到 `s` 的字母 $\rightarrow$ 往對應的格子「放 1 顆球」（`+1`）**
  * **看到 `t` 的字母 $\rightarrow$ 從對應的格子「拿 1 顆球」（`-1`）**

  **實際走一遍範例（`"rat"` 和 `"car"`）：**
  1. 看到 `s` 的 `'r'` $\rightarrow$ `r` 格子放 1 顆（`+1`）；看到 `t` 的 `'c'` $\rightarrow$ `c` 格子拿 1 顆（變成 `-1`，代表欠 1 顆）。
  2. 看到 `s` 的 `'a'` $\rightarrow$ `a` 格子放 1 顆（`+1`）；看到 `t` 的 `'a'` $\rightarrow$ `a` 格子拿 1 顆（**剛好抵消歸 `0`**）。
  3. 看到 `s` 的 `'t'` $\rightarrow$ `t` 格子放 1 顆（`+1`）；看到 `t` 的 `'r'` $\rightarrow$ `r` 格子拿 1 顆（**跟第 1 步的 `+1` 抵消歸 `0`**）。

  **最後怎麼看結果？**
  全部處理完之後，只要回頭檢查那 26 個格子：
  * **如果每一個格子都剛好是 `0`（不欠也不剩）：** 代表 `s` 放進去的每一顆球，都剛好被 `t` 一顆不差地拿走了 $\rightarrow$ **是 Anagram（回傳 `true`）**。
  * **只要有「任何一個」格子不是 `0`：** 不是多出了球（`+1`），就是倒欠了球（`-1`），像上面的 `c` 是 `-1`、`t` 是 `+1` $\rightarrow$ **不是 Anagram（回傳 `false`）**。

### 步驟三：ASCII 轉陣列索引的小技巧

因為題目保證只有 26 個小寫英文字母（`a`–`z`），而它們在 ASCII 編碼中是**連續的整數**（`'a'` = 97, `'b'` = 98, ..., `'z'` = 122）：

* `'a' - 'a'` $= 0$

* `'b' - 'a'` $= 1$

* ...

* `'z' - 'a'` $= 25$

所以我們只需要開一個長度為 26 的整數陣列 `int[] count = new int[26]`，就可以用 `s.charAt(i) - 'a'` 直接把字元對應到 `0 ~ 25` 的索引位置！

### 步驟四：檢查是否全部歸零

走訪 `count` 陣列中的每一個**值**，只要有任何一個不等於 `0`，代表有字元數量對不上，回傳 `false`；全部都是 `0` 才回傳 `true`。

## 3. 常見踩雷點（防呆提醒）

在寫第 4 步檢查計數器時，很容易手滑寫成：

```java
// ❌ 錯誤寫法：檢查到的是「索引 i」，不是「陣列裡的值 count[i]」
for (int i = 0; i < count.length; i++) {
    if (i != 0) {
        return false; // i = 1 時就會直接跳出並回傳 false！
    }
}
```

**建議解法：** 直接使用 **Enhanced for-loop（for-each）**，語意更清楚，也不會誤寫成索引變數：

```java
// ✅ 正確且乾淨的寫法
for (int c : count) {
    if (c != 0) {
        return false;
    }
}
```

## 4. Java 實作程式碼

### 解法 A：`int[26]` 陣列（小寫英文最佳解）

* **時間複雜度：** $O(n)$

* **空間複雜度：** $O(1)$（陣列長度固定為 26，不隨字串長度 $n$ 增加）

```java
package arrays_hashing;

public class P0242ValidAnagram {

    public boolean isAnagram(String s, String t) {
        if (s.length() != t.length()) {
            return false;
        }

        int[] count = new int[26];

        for (int i = 0; i < s.length(); i++) {
            count[s.charAt(i) - 'a']++;
            count[t.charAt(i) - 'a']--;
        }

        for (int c : count) {
            if (c != 0) {
                return false;
            }
        }

        return true;
    }
}
```

### 解法 B：`HashMap<Character, Integer>`（面試 Follow-up：支援 Unicode）

如果輸入包含中文、符號或其他 Unicode 字元，就無法用 `int[26]`，必須改用 `HashMap`。

* **時間複雜度：** $O(n)$

* **空間複雜度：** $O(k)$（$k$ 為字串中不同字元的種類數）

```java
package arrays_hashing;

import java.util.HashMap;
import java.util.Map;

public class P0242ValidAnagramUnicode {

    public boolean isAnagram(String s, String t) {
        if (s.length() != t.length()) {
            return false;
        }

        Map<Character, Integer> countMap = new HashMap<>();

        for (int i = 0; i < s.length(); i++) {
            char charS = s.charAt(i);
            char charT = t.charAt(i);

            countMap.put(charS, countMap.getOrDefault(charS, 0) + 1);
            countMap.put(charT, countMap.getOrDefault(charT, 0) - 1);
        }

        for (int c : countMap.values()) {
            if (c != 0) {
                return false;
            }
        }

        return true;
    }
}
```

## 5. `int[26]` vs `HashMap` 比較

| 比較項目 | `int[26]` 陣列 | `HashMap<Character, Integer>` | 
| ----- | ----- | ----- | 
| **適用範圍** | 僅限小寫英文 `a`–`z` | 支援所有 Unicode 字元 | 
| **效能開銷** | 極快（直接存取陣列，無額外物件） | 較慢（需算 Hash、會觸發 Autoboxing） | 
| **空間複雜度** | $O(1)$ | $O(k)$ | 

## 6. Python 對照解答與語法筆記

### 寫法一：字典 `dict` 計數（對應 Java 邏輯）

```python
class Solution:
    def isAnagram(self, s: str, t: str) -> bool:
        if len(s) != len(t):
            return False

        count_s, count_t = {}, {}

        for i in range(len(s)):
            count_s[s[i]] = 1 + count_s.get(s[i], 0)
            count_t[t[i]] = 1 + count_t.get(t[i], 0)

        return count_s == count_t
```

### 寫法二：`collections.Counter`（最精簡 Pythonic 寫法）

```python
from collections import Counter


class Solution:
    def isAnagram(self, s: str, t: str) -> bool:
        return Counter(s) == Counter(t)
```

* **語法對照：**

  * Python `dict.get(key, 0)` $\leftrightarrow$ Java `map.getOrDefault(key, 0)`

  * Python `count_s == count_t` 可以直接比較兩個字典的所有鍵值是否完全相同。

  * Python `Counter(s)` 會自動幫你把字串統計成「字元 $\rightarrow$ 出現次數」。