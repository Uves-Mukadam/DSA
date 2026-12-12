class Solution {
    public int minRefuelStops(int target, int startFuel, int[][] stations) {
   
        PriorityQueue<Integer> maxHeap = new PriorityQueue<>(Collections.reverseOrder()) ; 
        int fuel = startFuel ; 
        int stationCount = 0 ;  
        int i = 0  ; 
       
        while(fuel<target){
            while(i<stations.length && stations[i][0]<=fuel) {
            maxHeap.add(stations[i][1]) ;
            i++ ; 
            }

            if(maxHeap.isEmpty() ) return -1 ;
            stationCount++ ;        
            fuel+=maxHeap.poll();
            

        }
        return stationCount ; 
    }
}

