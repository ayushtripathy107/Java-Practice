class Solution {
    public boolean kLengthApart(int[] nums, int k) {
        int zeros = k; // Initialize to k so the first '1' is always valid

        for (int num : nums) {
            if (num == 1) {
                if (zeros < k) {
                    return false;
                }
                zeros = 0; // Reset count after encountering a '1'
            } else {
                zeros++;
            }
        }

        return true;
    }
}
