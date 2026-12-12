// Last updated: 12/12/2026, 6:42:00 AM
1class Solution {
2    public long maxProduct(int[] nums) {
3        int n = nums.length;
4
5        int max1 = Integer.MIN_VALUE;
6        int max2 = Integer.MIN_VALUE;
7
8        int min1 = Integer.MAX_VALUE;
9        int min2 = Integer.MAX_VALUE;
10
11        for(int i = 0; i < n; i++) {
12
13            if(nums[i] >= max1) {
14                max2 = max1;
15                max1 = nums[i];
16            } else if(nums[i] > max2) {
17                max2 = nums[i];
18            }
19
20            if(nums[i] <= min1) {
21                min2 = min1;
22                min1 = nums[i];
23            } else if(nums[i] < min2) {
24                min2 = nums[i];
25            }
26        }
27
28        long x = 100000L;
29
30        long ans1 = (long) max1 * max2 * x;
31        long ans2 = (long) min1 * min2 * x;
32        long ans3 = (long) min1 * max1 * (-x);
33
34        return Math.max(ans1, Math.max(ans2, ans3));
35    }
36}