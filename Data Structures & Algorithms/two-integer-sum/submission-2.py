class Solution:
    def twoSum(self, nums: List[int], target: int) -> List[int]:
        m = {}

        for i,num in enumerate(nums):
            m[num]=i

        for i,num in enumerate(nums):
            diff = target - num
            if diff in m and m[diff]!=i:
                return [i,m[diff]]
        return []

        