class Solution:
    def hasDuplicate(self, nums: List[int]) -> bool:

        # given list (nums)
        holding = []

        for num in nums:
            if num in holding: 
                return True # returns true if duplicate
                break
            elif len(nums) == len(holding):
                break
            else: 
                holding.append(num) # adds to holding if no duplicate
        return False