// Last updated: 11/30/2026, 3:28:17 PM
1class Solution {
2    public long maxSubarraySum(int[] nums, int k) {
3        long[] minpre = new long[k];
4        long sum = 0;
5        for(int i = 1; i<k; i++){
6            sum += nums[i-1];
7            minpre[i] = sum;
8        }
9        long max = Long.MIN_VALUE;
10        for(int i = k; i<=nums.length; i++){
11            sum += nums[i-1];
12            int r = i%k;
13            max = Math.max(max, sum-minpre[r]);
14            minpre[r] = Math.min(minpre[r], sum);
15        }
16        return max;
17    }
18}