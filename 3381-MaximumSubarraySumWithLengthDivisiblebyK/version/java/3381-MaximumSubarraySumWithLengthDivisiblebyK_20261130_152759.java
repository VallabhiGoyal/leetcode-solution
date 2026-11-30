// Last updated: 11/30/2026, 3:27:59 PM
1class Solution {
2    public long maxSubarraySum(int[] nums, int k) {
3        int n = nums.length;
4
5        long[] prefix = new long[n + 1];
6        for (int i = 1; i <= n; i++) {
7            prefix[i] = prefix[i - 1] + nums[i - 1];
8        }
9
10        long[] minPrefix = new long[k];
11        Arrays.fill(minPrefix, Long.MAX_VALUE);
12        minPrefix[0] = 0;
13
14        long sum = Long.MIN_VALUE;
15
16        for (int i = 1; i <= n; i++) {
17            int rem = i % k;
18
19            if (minPrefix[rem] != Long.MAX_VALUE) {
20                sum = Math.max(sum, prefix[i] - minPrefix[rem]);
21            }
22
23            minPrefix[rem] = Math.min(minPrefix[rem], prefix[i]);
24        }
25
26        return sum;
27    }
28}