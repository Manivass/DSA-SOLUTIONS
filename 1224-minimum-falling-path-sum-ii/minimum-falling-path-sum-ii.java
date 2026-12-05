class Solution {
    int[][] dp ;
    boolean[][] visited ;
    public int backtrack( int[][] arr , int i , int j ) {
        if( i >= arr.length ) return 0 ;
        if( visited[i][j] ) return dp[i][j] ;
        int min = Integer.MAX_VALUE ;
        for( int k = 0 ; k < arr.length ; k++ ) {
            if( k == j ) continue ;
            min = Math.min( min , arr[i][k] + backtrack(arr , i + 1 , k) ) ;
        }
        visited[i][j] = true ;
        dp[i][j] = min ;
        return min ;
    }
    public int minFallingPathSum(int[][] grid) {
        int min = Integer.MAX_VALUE ;
        int n = grid.length ;
        dp = new int[n][n] ;
        visited = new boolean[n][n] ;
        for( int i = 0 ; i < n ; i++ ) Arrays.fill(dp[i] , -1) ;
        for( int i = 0 ; i < grid[0].length ; i++ ) {
            min = Math.min(min , grid[0][i] + backtrack( grid , 1 , i  )) ;
        }
        return min ;
    }
}

