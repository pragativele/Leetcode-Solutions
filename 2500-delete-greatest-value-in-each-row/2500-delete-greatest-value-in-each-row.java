class Solution {
    public int deleteGreatestValue(int[][] grid) {
        for(int[] rows : grid){
            Arrays.sort(rows);
        }
        int m = grid.length;
        int n = grid[0].length;
        int ans = 0;
        for(int col=0; col<n; col++){
            int maxval = 0;
            for(int row=0; row<m; row++){
                maxval = Math.max(maxval, grid[row][col]);
            }
            ans += maxval;
        }
        return ans;
    }
}