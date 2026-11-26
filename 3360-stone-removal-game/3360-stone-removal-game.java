class Solution {
    public boolean canAliceWin(int n) {
      if(n<10) return false ; 
      int remaining = n ; 
      int sub = 10 ; 
      for(int i = 0 ; i<7 ; i++){
        if(remaining>=sub){
            remaining-=sub ; 
            sub-- ; 
        }
        else {
            if(i%2==0) return false ; 
            else return true ; 
        }
      }
      return true ; 
    }
}