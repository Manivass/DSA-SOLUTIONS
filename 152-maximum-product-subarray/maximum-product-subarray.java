class Solution {
    public int maxProduct(int[] nums) {
        int maxP = nums[0] ;
        int minP = nums[0] ;
        int max = nums[0] ;
        for( int i = 1 ; i < nums.length ; i++ ) {
            int maxSoFar = maxP ;
            maxP = Math.max( nums[i] , Math.max( maxSoFar * nums[i] , minP * nums[i] ) ) ;
            minP = Math.min( nums[i] , Math.min( maxSoFar * nums[i] , minP * nums[i] ) ) ;
            max = Math.max( max , maxP ) ;
        }
        return max ; 
    }
}