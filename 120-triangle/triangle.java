class Solution { 
    HashMap<String , Integer> dp = new HashMap<>() ;
    public int fn( List<List<Integer>> list , int row , int col ) {
        if( col > list.get(row).size() - 1 ) return Integer.MAX_VALUE ;
        if( row == list.size() - 1 ) return list.get(row).get(col) ; 
        String key = row +" - " + col ;
        if( dp.containsKey(key) ) return dp.get(key) ;
        int min = Integer.MAX_VALUE ;
        int bottom = fn( list , row + 1 , col ) ;
        int diagnol = fn( list , row + 1 , col + 1 ) ;
        min = Math.min( bottom , diagnol ) ;
        dp.put( key , min == Integer.MAX_VALUE ? Integer.MAX_VALUE : min + list.get(row).get(col) ) ;
        return dp.get(key) ;
     }
    public int minimumTotal(List<List<Integer>> triangle) {
        return fn( triangle , 0 , 0 ) ;
    }
}