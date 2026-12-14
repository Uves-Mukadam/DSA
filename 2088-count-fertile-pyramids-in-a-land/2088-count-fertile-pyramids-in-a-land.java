class Solution {
    public int countPyramids(int[][] grid) {
        int j = grid.length-1 ; 
        int[][] grid2 = new int[grid.length][grid[0].length] ; 
        for(int i = 0 ; i<grid.length ; i++ ){
            grid2[j] = grid[i].clone();
            j-- ; 
        } 
        int result = countInvPyramid(grid) ;
        result+=countInvPyramid(grid2) ; 
        return result ; 

    }
    int countInvPyramid(int[][] grid){
        int row = grid.length ; 
        int col = grid[0].length ;
        int res = 0 ; 

        for(int i =1 ; i<row ; i++){
            for(int j = 1 ; j<col-1 ; j++){
                if(grid[i][j]!=0 && grid[i-1][j]!=0) {
                    grid[i][j] = Math.min(grid[i-1][j-1] , grid[i-1][j+1]) + 1;  
                    res+=grid[i][j]-1 ; 
                }
                
            }
        }
        return res ; 
    }
}