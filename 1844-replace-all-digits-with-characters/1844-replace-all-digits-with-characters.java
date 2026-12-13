class Solution {
    public String replaceDigits(String s) {
        StringBuilder res = new StringBuilder() ;
        int prevChar = 0 ;  
        for(int i = 0 ; i <s.length(); i++){
            if(i%2==0){
                prevChar = s.charAt(i) ; 
                res.append(s.charAt(i)) ; 
            }
            else {
                int add = s.charAt(i) - '0' ;
                int conv = add+prevChar ; 
                char added = (char) conv ;  
                res.append(added) ; 
            }

        }
        return res.toString() ; 
    }
}