class Solution {
    public String reorganizeString(String s) {
        Map<Character,Integer> map = new HashMap<>() ; 
        for(int i = 0 ; i<s.length() ; i++){
            map.put(s.charAt(i),map.getOrDefault(s.charAt(i),0)+1) ; 
        }
        StringBuilder res = new StringBuilder() ; 
        PriorityQueue<Pair> maxHeap = new PriorityQueue<>(
            (a,b)->{
                if(a.first == b.first ) return Character.compare(b.second,a.second) ; 
                return b.first - a.first ; 
            }
        ) ;
        int i = 0 ; 
        for(char key : map.keySet()){
            maxHeap.add(new Pair(map.get(key),key)) ; 
        }
        while(!maxHeap.isEmpty()){
            Pair top = maxHeap.poll() ; 
             if(i==0 || res.charAt(i-1)!=top.second){
                res.append(top.second) ; 
                top.first-=1 ; 
                if(top.first>0){
                maxHeap.add(top) ; 
                }
                i++ ; 
             }  
             else {
               if(maxHeap.isEmpty()) return "" ;
               Pair top1 = maxHeap.poll() ; 
               res.append(top1.second) ;  
               i++ ; 
               top1.first-- ; 
               if(top1.first>0){
                maxHeap.add(top1) ; 
               }
               maxHeap.add(top) ; 
        }
    }
    return res.toString() ; 
}
}
class Pair{
    int first ; 
    char second ; 
    Pair(int f , char s ){
        first = f ; 
        second = s ; 
    }
}