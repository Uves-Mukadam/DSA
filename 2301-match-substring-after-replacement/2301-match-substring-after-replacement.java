class Solution {
    public boolean matchReplacement(String s, String sub, char[][] mappings) {
        Map<Character , Set<Character>> map = new HashMap<>() ; 
        for(int i = 0 ; i < mappings.length ; i++ ) {
            map.computeIfAbsent(mappings[i][0] , k -> new HashSet<>()).add(mappings[i][1]) ; 
        }
        int m = s.length() ;
        int n = sub.length() ; 
        for(int i = 0 ; i<=m-n ; i++){
            boolean found = true ; 
            for(int j = 0 ; j < n ;j++){
                  char c1 = sub.charAt(j) ; 
                  char c2 = s.charAt(i+j) ; 
                  if(c1!=c2 && !(map.containsKey(c1) && map.get(c1).contains(c2))){
                    found = false ; 
                    break ; 
                  }
            }
            if(found) return true ;
        }
        return false ; 
    }
}