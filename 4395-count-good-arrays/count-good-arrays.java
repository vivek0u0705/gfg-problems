class Solution {
    int[][] dp;
    int mod=(int)1e9+7;
    public int countGoodArrays(int[] nums) {
        int n=nums.length;
        int idx=0;
        int ans=0;
        int max=-(int)1e9;
        for(int i=0;i<n;i++){
            max=Math.max(max,nums[i]);
        }
        dp=new int[max+1][n];
        for(int i=0;i<=max;i++){
            Arrays.fill(dp[i],-1);
        }
        for(int i=1;i<=nums[0];i++){
            ans=(ans+f(i,idx+1,nums))%mod;
        }
    return ans;
    }
    public int f(int prev,int idx,int[] nums){
        if(idx==nums.length){
            return 1;
        } 
        if(dp[prev][idx]!=-1) return dp[prev][idx]; 
        int ans=0;
        for(int i=Math.max(1,prev-1);i<=Math.min(prev+1,nums[idx]);i++){
            int cur=Math.abs(prev-i);
            if(cur>1) continue;
            ans=(ans+f(i,idx+1,nums))%mod;
        }
    return dp[prev][idx]=ans;
    }
}