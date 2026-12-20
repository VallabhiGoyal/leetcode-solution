// Last updated: 12/20/2026, 8:36:10 AM
1class Solution {
2    public int countGoodArrays(int[] nums) {
3        int n = nums.length;
4        int MOD = 1_000_000_007;
5
6        if(n == 1) return nums[0] % MOD;
7        
8        int[] temp = nums.clone();
9
10        for(int i = 1; i<n; i++) {
11            temp[i] = Math.min(temp[i], temp[i-1]+1);
12        }
13        for(int i = n-2; i>=0; i--) {
14            temp[i] = Math.min(temp[i], temp[i+1]+1);
15        }
16
17        long[] dp = new long[102];
18        for(int i = 1; i <= temp[0]; i++) {
19            dp[i] = 1;
20        }
21
22        for(int i = 1; i<n; i++) {
23            long[] dp2 = new long[102];
24            for(int j = 1; j<= temp[i]; j++) {
25                long curr = dp[j-1] + dp[j] + dp[j+1];
26                dp2[j] = curr % MOD;
27            }
28            dp = dp2;
29        }
30
31        long ans = 0;
32        for(int i = 1; i<=temp[n-1]; i++) {
33            ans = (ans + (dp[i]%MOD)) % MOD;
34        }
35
36        return (int)(ans%MOD);
37    }
38}