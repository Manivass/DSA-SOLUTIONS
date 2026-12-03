class Solution {
    HashMap<String , Boolean> dp = new HashMap<>() ;
    public boolean backtrack( String s , List<String> words ) {
        int n = s.length() ;
        if( dp.containsKey(s) ) return dp.get(s) ;
        if( s.length() == 0 ) return true ;
        for( int i = 1 ; i <= n ; i++ ) {
            String str = s.substring( 0 , i ) ;
            if( words.contains(str) ) {
                boolean ans = backtrack( s.substring(i) , words ) ;
                if( ans ) {
                    return true ;
                }
            }
        }
        dp.put( s , false ) ; 
        return false ;
    }
    public boolean wordBreak(String s, List<String> wordDict) {
        return backtrack( s , wordDict ) ;
    }
}