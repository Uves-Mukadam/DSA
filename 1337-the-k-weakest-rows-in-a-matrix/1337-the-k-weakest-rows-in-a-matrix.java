class Solution {
    public int[] kWeakestRows(int[][] mat, int k) {
        PriorityQueue<Pair> heap = new PriorityQueue<>(
            (a,b) -> {
                if(a.second == b.second ) return b.first-a.first ; 
                return b.second-a.second ; 
            }
        ) ; 
        int i = 0 ; 
        int j = 0 ; 
        int n = mat[0].length ; 
        int soldier = 0 ;
        while( i < mat.length){
            if(mat[i][j] == 1 ) soldier++ ; 
            j++ ; 
            if(j==n){
                j = 0 ; 
                heap.add(new Pair(i,soldier)) ;
                if(heap.size()>k) heap.poll() ;  
                i++ ;
                soldier = 0 ; 
            }
        }
        int[] res = new int[k] ; 
        int l = k-1 ; 
        while(!heap.isEmpty()){
            res[l] = heap.poll().first ;
            l-- ;  
        }
        return res ; 
    }
}

class Pair{
    int first ; 
    int second ; 
    Pair(int f , int s ){
        first = f ; 
        second = s; 
    }
}