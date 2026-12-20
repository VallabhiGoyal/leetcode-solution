// Last updated: 12/20/2026, 8:39:27 AM
1class Solution {
2    public long extremumRatioSum(int[] nums) {
3        int n = nums.length;
4
5        long ans = 0;
6        for(int i = 0; i<n; i++){
7            int j = i;
8            while(j < n && nums[i] == nums[j]) j++;
9
10            long len = j-i;
11            ans += len*(len+1)/2;
12
13            i = j-1;
14        }
15
16        return ans;
17    }
18}