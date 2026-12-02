class Solution {
    HashMap<String , Integer> dp = new HashMap<>() ;
    public int decode( String s ) {

        int n = s.length() ;
        if( n == 0 ) return 1 ;
        if( s.equals("0") ) return 0 ;
        if( dp.containsKey(s) ) return dp.get(s) ;
        int ans = 0 ;
        String oneDigit = s.substring(n-1) ;
        if( !oneDigit.equals("0") ) {
            ans+= decode( s.substring( 0 , n-1 ) ) ;
        }
        if( s.length() >= 2 ) {
            String twoDigit = s.substring( n - 2 ) ;
            if(twoDigit.compareTo("10") >= 0 && twoDigit.compareTo("26") <= 0)
                ans+= decode( s.substring( 0 , n - 2 ) ) ;
        }
        dp.put( s , ans ) ; 
        return ans ; 
    }
    public int numDecodings(String s) {
        return decode(s) ;
    }
}