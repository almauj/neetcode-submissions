class Solution {
public:
    bool hasDuplicate(vector<int>& nums) {
        std::unordered_set<int> hashset;

        for (int num : nums) {
            if (hashset.contains(num)) {
                return true;
            } else {
                hashset.insert(num);
            }
        }

        return false;
    }
};