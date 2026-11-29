class Solution {
    public int[] productExceptSelf(int[] nums) {
        if (nums.length == 0) return new int[0];

        int[] output = new int[nums.length];

        // 1. Prefix products: output[i] = product of elements left of i
        int prefix = 1;
        for (int i = 0; i < nums.length; i++) {
            output[i] = prefix;
            prefix *= nums[i];
        }

        // 2. Multiply by suffix products: product of elements right of i
        int suffix = 1;
        for (int i = nums.length - 1; i >= 0; i--) {
            output[i] *= suffix;
            suffix *= nums[i];
        }

        return output;
    }
}