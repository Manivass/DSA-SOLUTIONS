class Solution {
    boolean[][] visited ;
    int[][] dp ;
    public int backtrack(int[][] grid ,  int i , int j , int m , int n ) {
        if( i == m - 1 && j == n - 1 ) return 1 ; 
        if( visited[i][j] ) return 0 ;
        if( dp[i][j] != -1 ) return dp[i][j] ;
        visited[i][j] = true ;
        int[] dr = { 0 , 1 } ;
        int[] dc = { 1 , 0 } ;
        int sum = 0 ;
        for( int k = 0 ; k < 2 ; k++ ) {
            int row = dr[k] + i ;
            int col  = dc[k] + j ;
            if( row < 0 || row >= m || col < 0 || col >= n ) continue ; 
            if( grid[row][col] == 1 ) continue ;
            sum += backtrack( grid , row , col , m , n ) ;
        }
        visited[i][j] = false ;
        dp[i][j] = sum ; 
        return sum ; 
    }
    public int uniquePathsWithObstacles(int[][] grid) {
        int m = grid.length ;
        int n = grid[0].length ; 
        if(grid[0][0] == 1 || grid[m-1][n-1] == 1) return 0;
        visited = new boolean[m][n] ;
        dp = new int[m][n] ;
        for( int i = 0 ; i < m ; i++ ) Arrays.fill( dp[i] , -1 ) ;
        return backtrack( grid ,  0 , 0 , m , n ) ;
    }
}