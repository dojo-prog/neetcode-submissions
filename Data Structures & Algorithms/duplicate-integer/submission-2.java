class Solution {
    public boolean hasDuplicate(int[] nums) {
        Arrays.sort(nums); 

        if (nums.length == 0) return false;

        int curr = nums[0];

        for (int i = 1; i < nums.length; i++) {
            if (curr == nums[i]) return true;
            curr = nums[i];
        }
        return false;
    }
}