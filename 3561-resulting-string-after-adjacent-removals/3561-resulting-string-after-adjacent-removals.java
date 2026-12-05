class Solution {
    public String resultingString(String s) {
        if(s.length()==1) return s ; 
        Deque<Character> stack = new ArrayDeque<>() ; 
        stack.push(s.charAt(0)) ; 
        int i = 1  ; 
        while(true){
            int diff = Math.abs(s.charAt(i)-stack.peek()) ;
            if(diff==1 || diff==25){
                stack.pop() ; 
            }
            else {
                stack.push(s.charAt(i)) ;

            }
            i++ ; 
             if(stack.isEmpty() && i<s.length()){
                stack.push(s.charAt(i)) ;
                i++ ; 
             }
            if(i==s.length()){
                StringBuilder res = new StringBuilder() ; 
                while(!stack.isEmpty()){
                   res.append(stack.pop()) ;  
                }
                return res.reverse().toString() ; 
            }  
           

            
        }
    }
}