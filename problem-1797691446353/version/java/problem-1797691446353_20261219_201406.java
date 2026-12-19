// Last updated: 12/19/2026, 8:14:06 PM
1class Solution {
2    public int countSubarrays(int[] nums) {
3        int n = nums.length;
4        if(n == 1) return 0;
5
6        Map<Integer, Integer> freq = new HashMap<>();
7        for(int i = 0; i<n; i++) {
8            freq.merge(nums[i], 1, Integer::sum);
9        }
10        
11        int count = 0;
12        for(int f : freq.values()) {
13            count += f-1;
14        }
15
16        return count;
17    }
18}