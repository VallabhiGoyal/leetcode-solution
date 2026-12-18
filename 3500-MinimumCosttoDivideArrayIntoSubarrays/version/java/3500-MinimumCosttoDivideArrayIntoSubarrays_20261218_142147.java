// Last updated: 12/18/2026, 2:21:47 PM
1class Solution {
2    public long minimumCost(int[] nums, int[] cost, int k) {
3        int n = nums.length;
4
5        long[] prefixNums = new long[n+1];
6        long[] prefixCost = new long[n+1];
7
8        for(int i = 0; i < n; i++) {
9            prefixNums[i+1] = prefixNums[i] + nums[i];
10            prefixCost[i+1] = prefixCost[i] + cost[i];
11        }
12
13        long[] dp = new long[n+1];
14
15        Arrays.fill(dp, Long.MAX_VALUE);
16        dp[n] = 0;
17
18        for(int i = n - 1; i >= 0; i--) {
19            for(int j = i; j < n; j++) {
20
21                long currentCost = 
22                    prefixNums[j+1] * 
23                    (prefixCost[j+1] - prefixCost[i])
24                    + (long) k * (prefixCost[n] - prefixCost[i])
25                    + dp[j+1];
26
27                dp[i] = Math.min(dp[i], currentCost);
28            }
29        }
30
31        return dp[0];
32    }
33}