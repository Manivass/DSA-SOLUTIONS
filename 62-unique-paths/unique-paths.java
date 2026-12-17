class Solution {
    boolean[][] visited ; 
    int[][] dp ; 
    public int backtrack( int i , int j , int m , int n ) {
        if( i < 0 || i >= m || j < 0 || j >= n ) return 0 ;
        if( visited[i][j] ) return 0 ;
        if( dp[i][j] != -1 ) return dp[i][j] ; 
        if( i == m - 1 && j == n - 1 ) return 1 ;
        visited[i][j] = true ;
        int sum = 0 ;
        int[] dr = { 0 , 1 } ;
        int[] dc = { 1 , 0 } ;
        for( int k = 0 ; k < 2 ; k++ ) {
            int row = dr[k] + i ;
            int col = dc[k] + j ;
            if( row < 0 || row >= m || col < 0 || col >= n ) continue ;
            sum += backtrack( row , col , m , n ) ;
        }
        visited[i][j] = false ;
        dp[i][j] = sum ; 
        return sum ;
    }
    public int uniquePaths(int m, int n) {
        visited = new boolean[m][n] ;
        dp = new int[m][n] ; 
        for( int i = 0 ; i < m ; i++ ) {
            for( int j = 0 ; j < n ; j++ ) dp[i][j] = -1 ;
        }
        return backtrack( 0 , 0 , m , n ) ;
    }
}