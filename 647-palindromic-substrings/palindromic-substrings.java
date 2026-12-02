class Solution {
    public int countSubstrings(String s) {
        int ans = 0 ;
        int n = s.length() ;
        boolean[][] dp = new boolean[n][n] ;
        for( int i = 0 ; i < s.length() ; i++ ) {
            dp[i][i] = true ;
            ans++ ;
            if( i < n - 1 && s.charAt(i) == s.charAt(i+1) ) {
                dp[i][i+1] = true ;
                ans++ ;
            }
        }
        for( int i = 3 ; i <= s.length() ; i++ ) {
            for( int j = 0 ; j <= n - i ; j++ ) {
                int k = i + j - 1 ;
                if( s.charAt(j) == s.charAt(k) && dp[j+1][k-1] == true ) {
                    dp[j][k] = true ;
                    ans++ ;
                }
            }
        }
        return ans ; 
    }
}