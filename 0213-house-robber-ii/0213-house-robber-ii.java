class Solution {
    public int rob(int[] nums) {
        int n= nums.length;
        int[] dp1= new int[n];
        int[] dp2= new int[n];

        Arrays.fill(dp1, -1);
        Arrays.fill(dp2, -1);

        int take= nums[0]+ helper(2, n-2, nums, dp1);
        int skip= helper(1, n-1, nums, dp2);

        return Math.max(take, skip);
    }
    private int helper(int i, int n, int[] nums, int[] dp){
        if(i>n) return 0;
        if(dp[i]!=-1) return dp[i];

        int take= helper(i+2, n, nums, dp)+nums[i];
        int skip= helper(i+1, n, nums, dp);

        return dp[i]=Math.max(take, skip);
    }
}