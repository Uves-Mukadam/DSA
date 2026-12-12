class Solution {
    public long maxProduct(int[] nums) {
        PriorityQueue<Long> minHeap = new PriorityQueue<>() ; 
        for(int i = 0 ; i < nums.length ; i++){
            Long val = Math.abs((long) nums[i]) ; 
            minHeap.add(val) ; 
            if(minHeap.size()>2) minHeap.poll() ; 
        }
        long first = minHeap.poll() ; 
        long second = minHeap.poll() ; 
        long res = (long) first*second*100000 ; 
        return res ; 
    }
}