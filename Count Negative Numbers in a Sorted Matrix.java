class Solution {
    public int countNegatives(int[][] grid) {
        int m = grid.length;
        int n = grid[0].length;
        
        int row = m - 1; // Start at the bottom-left corner
        int col = 0;
        int count = 0;
        
        while (row >= 0 && col < n) {
            if (grid[row][col] < 0) {
                // Since rows are sorted in non-increasing order,
                // all elements to the right in this row are also negative.
                count += (n - col);
                row--; // Move up to check the previous row
            } else {
                // Current element is non-negative, so move right
                col++;
            }
        }
        
        return count;
    }
}
