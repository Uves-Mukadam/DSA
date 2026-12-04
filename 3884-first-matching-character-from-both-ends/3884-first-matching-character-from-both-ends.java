class Solution {
    public int firstMatchingIndex(String s) {
        int n = s.length() ;  
        int res = Integer.MAX_VALUE ; 
        for(int i = 0 ; i<=n/2 ; i++){
            int j = n-i-1 ; 
            if(s.charAt(i)==s.charAt(j))
            res = Math.min(res,i) ; 
        }
        if(res==Integer.MAX_VALUE) return -1 ; 
        return res ; 
    }
}