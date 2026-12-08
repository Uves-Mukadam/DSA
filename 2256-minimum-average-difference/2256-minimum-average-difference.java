class Solution {
    public int minimumAverageDifference(int[] nums) {
        long totalSum = 0 ; 
        for(int i = 0 ; i<nums.length ;i++){
            totalSum+=nums[i] ; 
        }
        long currSum = 0 ; 
        int currElement = 0 ;
        int remainingElement = 0 ;       
        long remainingSum = 0 ;
        long avgFirst = 0 ; 
        long avgLast = 0 ; 
        long minDiff = Integer.MAX_VALUE ; 
        int res = 0 ; 
        for(int i = 0 ; i<nums.length ; i++){
            currElement = i+1 ;
            remainingElement = nums.length-i-1 ;  
            currSum+=nums[i] ; 
            remainingSum = totalSum-currSum ;
            avgFirst = currSum/currElement ; 
            if(remainingElement == 0 ) {
                avgLast = 0  ;
            }
            else {
            avgLast = remainingSum/remainingElement ; 
            }
            long diff = Math.abs(avgLast-avgFirst) ;
            if(diff < minDiff ) {
                   res = i ; 
                   minDiff = diff ; 
            }

        }
        return res ; 
    }
}