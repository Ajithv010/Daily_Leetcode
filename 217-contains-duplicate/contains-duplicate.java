import java.util.HashSet;

class Solution {
    public boolean containsDuplicate(int[] nums) {
        HashSet<Integer> value = new HashSet<>();

        for (int i = 0; i < nums.length; i++) {

            if (value.contains(nums[i])) {
                return true;
            }

            value.add(nums[i]);
        }

        return false;
    }
}