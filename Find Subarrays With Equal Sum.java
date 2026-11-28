import java.util.HashSet;
import java.util.Set;

class Solution {
    public boolean findSubarrays(int[] nums) {
        Set<Integer> seenSums = new HashSet<>();
        
        for (int i = 0; i < nums.length - 1; i++) {
            int currentSum = nums[i] + nums[i + 1];
            
            // If this sum was already seen at a different starting index, return true
            if (!seenSums.add(currentSum)) {
                return true;
            }
        }
        
        return false;
    }
}
