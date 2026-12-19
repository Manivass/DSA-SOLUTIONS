class Solution {
    int[][] dp ; 
    public int backtrack( int[][] grid , int row , int col ) {
        if( row < 0 || row >= grid.length || col < 0 || col >= grid[0].length ) return Integer.MAX_VALUE ;
        if( row == grid.length - 1 ) return grid[row][col] ;
        if( dp[row][col] != Integer.MAX_VALUE ) return dp[row][col] ;
        int down = backtrack( grid , row + 1 , col ) ;
        int leftDown = backtrack( grid , row + 1 , col - 1 ) ;
        int rightDown = backtrack( grid , row + 1 , col + 1 ) ;
        int min = Math.min(down, Math.min(leftDown, rightDown));

        dp[row][col] = grid[row][col] + min;

        return dp[row][col];

    }
    public int minFallingPathSum(int[][] matrix) {
        int m = matrix.length ;
        int n = matrix[0].length ; 
        int min = Integer.MAX_VALUE ;
        dp = new int[m][n] ;
        for( int i = 0 ; i < m ; i++ ) Arrays.fill( dp[i] ,Integer.MAX_VALUE ) ;
        for( int i = 0 ; i < n ; i++ ) {
            min = Math.min( min , backtrack( matrix , 0 , i ) ) ;
        }
        return min ; 
    }
}