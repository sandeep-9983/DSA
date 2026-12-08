class Solution {
    public int minimumAverageDifference(int[] nums) {
        int n=nums.length;
        long prefix[]=new long[n];
        long avg=0;
        long minavg=Integer.MAX_VALUE;
        int minidx=0;
        for(int i=0;i<n;i++){
            prefix[i]=i==0?nums[0]:prefix[i-1]+nums[i];
        }
        for(int i=0;i<n;i++){
            long curr=prefix[i];
            long rem=prefix[n-1]-curr;
            if(i==n-1){
                avg=curr/(i+1);
            }else{
                avg=Math.abs((curr/(i+1))-(rem/(n-i-1)));
            }
            if(avg<minavg){
                minavg=avg;
                minidx=i;
            }
        }
        return minidx;
    }
}