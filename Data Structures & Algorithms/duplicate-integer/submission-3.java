
class Solution {
    public boolean hasDuplicate(int[] nums) {
        // create hashset
        HashSet<Integer> hashset = new HashSet();

        for (int num : nums) {
            if (hashset.contains(num)) {
                return true;
            }
            else {
                hashset.add(num);
            }
        }

        return false;
    }
}