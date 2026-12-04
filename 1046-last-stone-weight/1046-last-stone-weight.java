class Solution {
    public int lastStoneWeight(int[] stones) {
     if(stones.length == 1) return stones[0] ; 
     PriorityQueue<Integer> maxHeap = new PriorityQueue<>(Collections.reverseOrder()) ; 
     for(int i = 0 ; i < stones.length ;i++){
             maxHeap.add(stones[i]) ; 
     }
     while(maxHeap.size()>1){ 
        int heavy = maxHeap.poll() ; 
        int lessHeavy = maxHeap.poll() ; 
        int diff = heavy - lessHeavy ; 
        if(diff>0) maxHeap.add(diff) ; 
     }
      if(maxHeap.size()==0) return 0 ; 
      return maxHeap.poll() ; 
    }
}