class Solution {
    public int rob(int[] nums) {
        if( nums.length == 1 ) return nums[0] ;
        if( nums.length == 2 ) return Math.max(  nums[0] , nums[1] ) ;
        List<Integer> dp = new ArrayList<>() ;
        dp.add(nums[0]) ;
        dp.add( Math.max( nums[0] , nums[1] ) ) ;
        for( int i = 2 ; i < nums.length ; i++ ) {
            dp.add( Math.max( nums[i] + dp.get( i - 2 ) , dp.get( i - 1 ) ) ) ;
        }
        System.out.println(dp) ; 
        return dp.get( dp.size() - 1 ) ; 
    }
}