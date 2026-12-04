class Solution {
    public int recur(int [] nums, int [] dp, int i , int n){
        if(i >= n){
            return 0;
        }
        if(dp[i] != -1){
            return dp[i];
        }
        dp[i] = Math.max(recur(nums,dp,i + 2, n) + nums[i], recur(nums,dp,i + 1,n));
        return dp[i];
    }
    public int rob(int[] nums) {
        int n = nums.length;
        int [] dp = new int [n + 1];
        Arrays.fill(dp,-1);
        return recur(nums,dp,0,n);
    }
}