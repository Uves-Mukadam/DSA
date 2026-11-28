class Solution {
    public List<Integer> findClosestElements(int[] arr, int k, int x) {
        PriorityQueue<Pair> maxHeap = new PriorityQueue<>(
            (a,b) -> {
                if(a.second!=b.second) return b.second - a.second ; 
                return b.first - a.first ; 
            }
        ) ; 
        List<Integer> res = new ArrayList<>() ; 
        for(int i = 0 ; i < arr.length ; i++) {
            int dist = Math.abs(arr[i]-x) ; 
            maxHeap.add(new Pair(arr[i] , dist)) ; 
            if(maxHeap.size()>k) maxHeap.poll() ; 
        }
        while(!maxHeap.isEmpty()){
            res.add(maxHeap.poll().first) ; 
        }
        Collections.sort(res) ; 
        return res ; 
    }
}

class Pair{
    int first ; 
    int second ; 
    Pair(int f , int s){
        first = f ; 
        second = s ; 
    }
}