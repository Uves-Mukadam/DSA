class Solution {
    public int fib(int n) {
        if(n==0) return 0 ; 
        int first = 0 ;
        int second = 1; 
        int temp = 0 ; 
        for(int i=1 ; i<n ; i++){
            temp = second ; 
            second = second+first ; 
            first = temp ; 
        }
        return second ; 
    }
}