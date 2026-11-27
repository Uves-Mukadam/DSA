class Solution {
    public int[] topKFrequent(int[] nums, int k) {
        int[] res = new int[k] ;
          PriorityQueue<Pair> minHeap = new PriorityQueue<>(
            (a,b) -> {
                if(a.second!=b.second) return a.second-b.second ; 
                return  a.first-b.first ; 
            }
        ) ; 
        Map<Integer , Integer> map = new HashMap<>() ; 
        for(int i = 0 ; i<nums.length ; i++){
            map.put(nums[i] , map.getOrDefault(nums[i],0)+1) ; 
        }
        for(int key : map.keySet()){
            minHeap.add(new Pair(key , map.get(key))) ; 
            if(minHeap.size()>k) minHeap.poll() ; 
        } 
        for(int i = 0 ; i < k ; i++ ){
           res[i] = minHeap.poll().first ; 
        }
         
           return res ; 
    }
}
class Pair{
    int first ; 
    Integer second ; 
    Pair(int f , Integer s ){
        first = f ;
        second = s ; 
    }
}