class Solution {
    public int countGoodSubstrings(String s) {
        int count = 0;
        
        // Loop stops at s.length() - 3 to prevent StringIndexOutOfBoundsException
        for (int i = 0; i <= s.length() - 3; i++) {
            char first = s.charAt(i);
            char second = s.charAt(i + 1);
            char third = s.charAt(i + 2);
            
            // Check if all three characters are distinct
            if (first != second && first != third && second != third) {
                count++;
            }
        }
        
        return count;
    }
}
