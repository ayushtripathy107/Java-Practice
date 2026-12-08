class Solution {
    public int minimumAverageDifference(int[] nums) {
        int n = nums.length;
        long totalSum = 0;
        
        // 1. Calculate the total sum of the array
        for (int num : nums) {
            totalSum += num;
        }
        
        long prefixSum = 0;
        long minDiff = Long.MAX_VALUE;
        int bestIndex = 0;
        
        // 2. Iterate through each split index i
        for (int i = 0; i < n; i++) {
            prefixSum += nums[i];
            long suffixSum = totalSum - prefixSum;
            
            // Left side has (i + 1) elements
            long leftAvg = prefixSum / (i + 1);
            
            // Right side has (n - i - 1) elements; average is 0 if empty
            long rightAvg = (i == n - 1) ? 0 : suffixSum / (n - i - 1);
            
            long diff = Math.abs(leftAvg - rightAvg);
            
            // Strictly less than (<) ensures we keep the smallest index on ties
            if (diff < minDiff) {
                minDiff = diff;
                bestIndex = i;
            }
        }
        
        return bestIndex;
    }
}
