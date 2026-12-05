class Solution {
    int[][] dp ;
    public int backtrack( int i , int j , int m , int n ) {
        if( i < 0 || i >= m || j < 0 || j >= n ) return 0 ;
        if( i == m - 1 && j == n - 1 ) return 1 ;
        if( dp[i][j] != -1 ) return dp[i][j] ;
        int bottom = backtrack( i + 1 , j , m , n ) ;
        int right = backtrack( i , j + 1 , m , n ) ;
        dp[i][j] = bottom + right ; 
        return bottom + right ; 
    }
    public int uniquePaths(int m, int n) {
        dp = new int[m][n] ;
        for( int i = 0 ; i < m ; i++ ) {
            for( int j = 0 ; j < n ; j++ ) dp[i][j] = -1 ; 
        }
        return backtrack( 0 , 0 , m , n ) ;
    }
}