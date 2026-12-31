class Solution {
    public int findCenter(int[][] edges) {
        int res = 0 ;
        int k = 0 ;  
        Map<Integer , Integer> map = new HashMap<>() ; 
        for(int i = 0 ; i < edges.length ; i++){
            map.put(edges[i][0] , map.getOrDefault(edges[i][0],0)+1) ; 
             map.put(edges[i][1] , map.getOrDefault(edges[i][1],0)+1) ; 
        }
        for(int key : map.keySet()){
            if(map.get(key)>k) {
                k = map.get(key) ; 
                res = key ; 
            }
        }
        return res ; 
    }
}