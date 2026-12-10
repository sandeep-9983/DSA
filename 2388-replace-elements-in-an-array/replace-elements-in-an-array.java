class Solution {
    public int[] arrayChange(int[] nums, int[][] operations) {
        int n=nums.length;
        int o=operations.length;
        int idx=0;
       HashMap<Integer,Integer>map=new HashMap<>();
       for(int i=0;i<n;i++){
        map.put(nums[i],i);
       }
       for(int i=0;i<o;i++){
        int v=operations[i][0];
        int cv=operations[i][1];
        if(map.containsKey(v)){
             idx=map.get(v);
            nums[idx]=cv;
        }
        map.remove(v);
        map.put(cv,idx);

       }
       return nums;

        
    }
}