class Solution {
    public int[][] kClosest(int[][] points, int k) {
        PriorityQueue<Pair> maxHeap = new PriorityQueue<>(
            (a,b) -> {
                return b.second - a.second ; 
            }
        ) ; 
        int[][] res = new int[k][] ; 
        int dist = 0 ; 
        for(int i = 0 ; i < points.length ;i++){
            dist = (points[i][0]*points[i][0])+(points[i][1]*points[i][1]) ;
            maxHeap.add(new Pair(points[i] , dist)) ; 
            if(maxHeap.size() > k) maxHeap.poll() ;  
        }
       for(int i = 0 ; i<k ; i++){
        res[i] = maxHeap.poll().first ; 
       }
       return res ; 

    }
    
}


class Pair{
    int[] first ;
    int second ; 
    Pair(int[] f , int s){
        first = f ; 
        second = s ;  
    }
}