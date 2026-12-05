class Solution {
    int[][] dp ;
    public int backtrack(int[][] grid, int i, int j) {

        int m = grid.length;
        int n = grid[0].length;

        if (i == m - 1 && j == n - 1) {
            return Math.max(1, 1 - grid[i][j]);
        }
        if( dp[i][j] != -1 ) return dp[i][j] ;

        int right = Integer.MAX_VALUE;
        int bottom = Integer.MAX_VALUE;

        if (j + 1 < n) {
            right = backtrack(grid, i, j + 1);
        }

        if (i + 1 < m) {
            bottom = backtrack(grid, i + 1, j);
        }

        int required = Math.min(right, bottom);
        dp[i][j] = Math.max(1, required - grid[i][j]); 

        return dp[i][j];
    }

    public int calculateMinimumHP(int[][] grid) {
        int m = grid.length ;
        int n = grid[0].length ;
        dp = new int[m][n] ;
        for( int[] arr : dp ) Arrays.fill(arr , -1) ; 
        return backtrack(grid, 0, 0);
    }
}