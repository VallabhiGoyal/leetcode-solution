// Last updated: 12/19/2026, 8:04:00 PM
1class Solution {
2    public double extremumRatioSum(int[] nums) {
3        int n = nums.length;
4
5        double sum = 0;
6
7        for(int i = 0; i<n; i++) {
8            double min = nums[i];
9            double max = nums[i];
10            for(int j = i; j<n; j++){
11                min = Math.min(nums[j], min);
12                max = Math.max(nums[j], max);
13
14                sum += (max / min);
15            }
16        }
17
18        return sum;
19    }
20}