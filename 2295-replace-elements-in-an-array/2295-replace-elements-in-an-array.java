class Solution {
    public int[] arrayChange(int[] nums, int[][] operations) {
        int[] res = new int [nums.length] ; 
        Map<Integer,Integer> map = new HashMap<>() ; 
        for(int i = 0 ; i < nums.length ; i++){
            map.put(nums[i] , i ) ;
        }
        for(int i = 0 ; i<operations.length ; i++){
            map.put(operations[i][1] , map.get(operations[i][0])) ; 
            map.remove(operations[i][0]) ; 
        }
        for(int key : map.keySet()){
            res[map.get(key)] = key ; 
        }
        return res ; 
    }
}