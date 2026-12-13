// Last updated: 12/13/2026, 8:30:57 AM
1class Solution {
2    public int longestGoodSubsequence(int[] nums) {
3        int n = nums.length;
4        if(n <= 1) return 1;
5
6        Set<Integer> set = new HashSet<>();
7        
8        int[] dp = new int[n];
9        Arrays.fill(dp, 1);
10        int ans = 1;
11
12        for(int i = 0; i<n; i++) {
13            for(int j = 0; j<i; j++) {
14                int diff = Math.abs(nums[i] - nums[j]);
15                if(set.contains(diff) || isPrime(diff)) {
16                    set.add(diff);
17                    dp[i] = Math.max(dp[i], dp[j] + 1);
18                }
19            }
20            ans = Math.max(ans, dp[i]);
21        }
22
23        return ans;
24    }
25
26    public boolean isPrime(int n) {
27        if(n == 1) return false;
28        if(n == 2) return true;
29        if(n % 2 == 0) return false;
30
31        for(int i = 3; i*i <=n; i += 2) {
32            if(n % i == 0) return false;
33        }
34
35        return true;
36    }
37}