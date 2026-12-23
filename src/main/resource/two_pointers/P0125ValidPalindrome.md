# LeetCode 125. Valid Palindrome（驗證迴文串）

* **難度：** Easy
* **類別：** Two Pointers（雙指標）
* **核心觀念：** 左右雙指標夾擠、短路求值（Short-circuit Evaluation）、原地比對（In-place）

---

## 1. 題目理解

給定一個字串 `s`，在**只考慮英文字母與數字**且**忽略大小寫**的前提下，判斷它是否為迴文（Palindrome，從左讀到右與從右讀到左完全一樣）。

**範例：**
* `s = "A man, a plan, a canal: Panama"` $\rightarrow$ 清洗後為 `"amanaplanacanalpanama"` $\rightarrow$ `true`
* `s = "race a car"` $\rightarrow$ 清洗後為 `"raceacar"` $\rightarrow$ `false`
* `s = " "` $\rightarrow$ 清洗後為空字串 `""` $\rightarrow$ `true`

---

## 2. 詳細解題思考過程

### 思考一：直覺做法（清洗 + 反轉）
先用迴圈或正則表達式把字串裡的空白、標點符號全部過濾掉，全部轉成小寫存成新字串 `cleaned`，再比較 `cleaned` 和它反轉後的結果是否相等。
* **缺點：** 需要額外建立新字串（甚至反轉複本），空間複雜度為 $O(n)$。

### 思考二：最佳化做法（原地左右雙指標夾擠：對撞雙指標 (Two Pointers)

不使用額外陣列或 `StringBuilder` 儲存過濾後的字串，而是直接在原字串上操作，將空間複雜度壓低至 $O(1)$：

1. **初始化指標**：設定左指標 `left = 0`，右指標 `right = s.length() - 1`。
2. **外層迴圈**：當 `left < right` 時持續進行比對。
3. **跳過無效字元**：
   * 左指標向右移動，直到遇到英數字元（需注意 `left < right` 邊界）。
   * 右指標向左移動，直到遇到英數字元（需注意 `left < right` 邊界）。
4. **統一轉小寫並比對**：若兩側字元不相等，直接回傳 `false`。
5. **收縮範圍**：比對成功後，`left++` 且 `right--`，繼續下一輪判斷。
6. **結束條件**：迴圈順利結束未發現不符，回傳 `true`。

### 複雜度分析
* **時間複雜度**：$O(n)$，左右指標各自最多遍歷字串一次。
* **空間複雜度**：$O(1)$，僅使用常數個指標變數。

---

## 3. 核心知識點與防呆細節

### 重點一：為什麼內層 `while` 必須重複寫 `left < right`？
> **白話比喻：** 外層 `while (left < right)` 是**門口警衛**（進場前檢查一次），內層的 `left < right` 是**煞車**（在裡面衝刺時防止撞牆越界或交錯）。

因為外層條件只會在每一大圈開始前檢查一次，一旦進入內層迴圈，指標就會不斷移動。如果不加煞車：
1. **指標越界：** 遇到 `".,."` 或 `"   "` 這種全是標點/空白的字串，`left` 會一路加到超出字串長度，拋出 `StringIndexOutOfBoundsException`（Python 則是 `IndexError`）。
2. **指標交錯：** 遇到 `"a.,a"` 時，`left` 與 `right` 可能會錯過彼此，去比對已經檢查過的字元。

### 重點二：`&&` 的短路求值（Short-circuit Evaluation）順序
內層迴圈條件的**順序絕對不能對調**：

* **正確寫法：**
  ```java
  while (left < right && !Character.isLetterOrDigit(s.charAt(left)))
  ```
  Java 會先判斷左邊的 `left < right`，如果已經不成立（`false`），右邊的 `s.charAt(left)` 根本不會執行，完美避免越界。

* **錯誤寫法：**
  ```java
  while (!Character.isLetterOrDigit(s.charAt(left)) && left < right)
  ```
  如果 `left` 已經越界，程式還是會先執行 `s.charAt(left)`，直接拋出越界例外。

---

## 4. 複雜度比較

| 解法 | 時間複雜度 | 空間複雜度 | 說明 |
| :--- | :---: | :---: | :--- |
| **原地左右雙指標** | $O(n)$ | $O(1)$ | 面試最佳解，不產生額外字串物件 |
| **清洗字串 + 反轉比對** | $O(n)$ | $O(n)$ | 程式碼簡短（如 Python 一行解），但佔用額外記憶體 |

---

## 5. Java 實作程式碼

```java
package two_pointers;

/**
 * LeetCode 125. Valid Palindrome
 * Category: Two Pointers
 * Time: O(n), Space: O(1)
 */
public class P0125ValidPalindrome {

    public boolean isPalindrome(String s) {
        int left = 0, right = s.length() - 1;

        while (left < right) {
            // 跳過左側非英數字元
            while (left < right && !Character.isLetterOrDigit(s.charAt(left))) {
                left++;
            }
            // 跳過右側非英數字元
            while (left < right && !Character.isLetterOrDigit(s.charAt(right))) {
                right--;
            }

            // 轉小寫後比對
            if (Character.toLowerCase(s.charAt(left)) != Character.toLowerCase(s.charAt(right))) {
                return false;
            }

            left++;
            right--;
        }

        return true;
    }

    public static void main(String[] args) {
        P0125ValidPalindrome solution = new P0125ValidPalindrome();

        System.out.println(solution.isPalindrome("A man, a plan, a canal: Panama")); // true
        System.out.println(solution.isPalindrome("race a car"));                     // false
        System.out.println(solution.isPalindrome(" "));                              // true
    }
}
```

---

## 6. Python 對照解答與語法筆記

### 寫法一：左右雙指標（最佳空間 $O(1)$）

```python
class Solution:
    def isPalindrome(self, s: str) -> bool:
        left, right = 0, len(s) - 1

        while left < right:
            while left < right and not s[left].isalnum():
                left += 1
            while left < right and not s[right].isalnum():
                right -= 1

            if s[left].lower() != s[right].lower():
                return False

            left += 1
            right -= 1

        return True
```

### 寫法二：清洗字串 + 切片反轉（Pythonic 寫法，空間 $O(n)$）

```python
class Solution:
    def isPalindrome(self, s: str) -> bool:
        cleaned = [c.lower() for c in s if c.isalnum()]
        return cleaned == cleaned[::-1]
```

* **語法對照：**
  * Python `c.isalnum()` $\leftrightarrow$ Java `Character.isLetterOrDigit(c)`
  * Python `c.lower()` $\leftrightarrow$ Java `Character.toLowerCase(c)`
  * Python `not` $\leftrightarrow$ Java `!`
  * Python `cleaned[::-1]`：利用負步長切片反轉 list 或字串。

---

## 7. 面試延伸知識與 Follow-up

1. **「如果輸入字串可能是 `null` 怎麼辦？」**
   LeetCode 保證輸入不為 `null`，但在實務開發中可在開頭與面試官確認規格（例如 `if (s == null) return false;`）。
2. **「如果題目限定只能算 ASCII 英數字（不含其他語言的字母）？」**
   Java 的 `Character.isLetterOrDigit(char)` 支援大部分 Unicode 字母與數字。若面試官要求嚴格限定 ASCII，可自行寫 helper method 判斷：
   ```java
   private boolean isAsciiAlphaNumeric(char c) {
       return (c >= 'a' && c <= 'z')
           || (c >= 'A' && c <= 'Z')
           || (c >= '0' && c <= '9');
   }
   ```
3. **延伸題型推薦：**
   * **LeetCode 680. Valid Palindrome II（Easy）：** 允許最多刪除一個字元，判斷能否變成迴文（左右雙指標遇到不相等時，嘗試跳過左邊或跳過右邊其中一種）。
   * **LeetCode 167. Two Sum II（Medium）：** 同樣使用左右雙指標夾擠，將空間複雜度壓到 $O(1)$。

## 8. 延伸知識：底層效能差異解析

| 比較項目 | `Character.isLetterOrDigit()` | 手寫 ASCII 區間判斷 |
| :--- | :--- | :--- |
| **支援範圍** | 完整 Unicode 字元集（含多國語言） | 僅限標準 ASCII（`0-9`, `A-Z`, `a-z`） |
| **底層機制** | 讀取 `CharacterData` 靜態陣列進行位元遮罩查表 | 純 CPU 暫存器整數大小比較 |
| **記憶體存取** | 需讀取靜態屬性表（可能引發 Cache Miss） | 無額外記憶體表格存取 |
| **適用場景** | 企業專案開發、一般技術面試 | 明確限制 ASCII 的演算法競賽 / 極限效能調校 |

### 位元運算 `(c | 32)` 轉小寫原理
* ASCII 中大寫與小寫字母相差 `32`（二進位第 6 個位元 `0010 0000`）：
  * `'A'` = `65` (`0100 0001`) ➔ `65 | 32` = `97` (`0110 0001` = `'a'`)
* 數字 `'0'`~`'9'`（ASCII `48`~`57`）第 6 個位元本來就是 `1`，執行 `| 32` 後數值完全不變，因此可安全直接比對。