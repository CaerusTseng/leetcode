from collections import Counter


class SolutionA:
    def isAnagram(self, s: str, t: str) -> bool:
        # 1. 長度不同直接提早結束
        if len(s) != len(t):
            return False

        # 2. 建立兩個字典分別統計字元出現次數
        count_s, count_t = {}, {}

        # 3. 同時走訪 s 與 t 的每個字元
        for i in range(len(s)):
            # dict.get(key, 0) 的意思是：如果 key 存在就取它的值，不存在就預設為 0
            count_s[s[i]] = 1 + count_s.get(s[i], 0)
            count_t[t[i]] = 1 + count_t.get(t[i], 0)

        # 4. Python 的 dict 可以直接用 == 比較（會檢查所有 key 和對應的 value 是否完全相同）
        return count_s == count_t


class SolutionB:
    def isAnagram(self, s: str, t: str) -> bool:
        return Counter(s) == Counter(t)
