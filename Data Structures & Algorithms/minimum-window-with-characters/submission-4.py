class Solution:
    def minWindow(self, s: str, t: str) -> str:
        target=Counter(t)
        window = defaultdict(int)

        have = 0
        need = len(target)

        l=0
        min_l = float("inf")
        start = 0

        for r in range(len(s)):
            char = s[r]
            window[char]+=1

            if char in target and window[char] == target[char]:
                have+=1
            while have == need:
                if r-l+1<min_l:
                    min_l = r-l+1
                    start = l
                lchar = s[l]
                window[lchar]-=1
                if lchar in target and window[lchar] < target[lchar]:
                    have-=1
                l+=1

        if min_l == float("inf"):
            return ""

        return s[start:start+min_l]