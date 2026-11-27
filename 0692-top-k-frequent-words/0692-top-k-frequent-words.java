class Solution {
    public List<String> topKFrequent(String[] words, int k) {
        List<String> list = new ArrayList<>() ; 
        PriorityQueue<Pair> minHeap = new PriorityQueue<>(
            (a,b) -> {
                if(a.second!=b.second) return b.second - a.second ; 

                return a.first.compareTo(b.first) ; 
            }
        ) ; 
        Map<String , Integer> map = new HashMap<>() ; 
        for(int i = 0 ; i < words.length ; i++){
            map.put(words[i] , map.getOrDefault(words[i],0)+1) ; 
        }
        for(String key : map.keySet()){
            minHeap.add(new Pair(key ,map.get(key) ));
            
        }

        for(int i = 0 ; i<k ; i++){
            list.add(minHeap.poll().first) ; 
        }
        return list ; 
    }
}
class Pair { 
    String first ; 
    Integer second ; 
    Pair(String f , Integer s) {
        first = f ;
        second = s ;
    }
}