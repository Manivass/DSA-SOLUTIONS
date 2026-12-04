class Solution {
    int[][] dp ;
    public int fn( int[] arr , int target , int st ) {
        if( target == 0 ) return 1 ;
        if( target < 0 ) return 0 ;
        if( dp[target][st] != -1 ) return dp[target][st] ;
        int ans = 0 ;
        for( int i = st ; i < arr.length ; i++ ) {
            ans += fn( arr , target - arr[i] , i ) ;
        }
        dp[target][st] = ans ; 
        return ans ; 
    }
    public int change(int amount, int[] coins) {
        dp = new int[amount+1][coins.length] ;
        for( int[] arr : dp ) Arrays.fill(  arr , -1 ) ;
        return fn( coins , amount , 0  ) ;
    }
}