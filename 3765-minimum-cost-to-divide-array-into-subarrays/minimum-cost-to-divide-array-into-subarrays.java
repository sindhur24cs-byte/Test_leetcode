class Solution {
    public long minimumCost(int[] nums, int[] cost, int k) {
        int n = nums.length;
        long[] prefNum = new long[n + 1];
        long[] prefCost = new long[n + 1];
        
        for (int i = 0; i < n; i++) {
            prefNum[i + 1] = prefNum[i] + nums[i];
            prefCost[i + 1] = prefCost[i] + cost[i];
        }
        
        long[] dp = new long[n + 1];
        
        for (int l = n - 1; l >= 0; l--) {
            long minCost = Long.MAX_VALUE;
            long penalty = (long) k * (prefCost[n] - prefCost[l]);
            
            for (int r = l; r < n; r++) {
                long subarrayCost = prefNum[r + 1] * (prefCost[r + 1] - prefCost[l]);
                minCost = Math.min(minCost, subarrayCost + penalty + dp[r + 1]);
            }
            
            dp[l] = minCost;
        }
        
        return dp[0];
    }
}