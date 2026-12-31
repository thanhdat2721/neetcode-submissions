class Solution:
    def hasDuplicate(self, nums: List[int]) -> bool:
        no_dup_set = set()

        for num in nums:
            no_dup_set.add(num)
        return len(no_dup_set)!=len(nums)