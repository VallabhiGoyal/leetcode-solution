// Last updated: 1/2/2027, 8:31:37 PM
1class Solution {
2    public int longestValidSubarray(int[] nums) {
3        int n = nums.length;
4
5        int maxLen = 0;
6        for(int i = 0; i < n; i++) {
7            long temp = 0;
8            
9            Set<Integer> set = new HashSet<>();
10            
11            for(int j = i; j < n; j++) {
12                temp += nums[j];
13
14                set.add(nums[j]);
15
16                int len = j - i +1;
17                
18                if(len > maxLen && (temp % len) == 0) {
19                    if(!set.contains((int)(temp / len))) {
20                        maxLen = len;
21                    }
22                }
23            }
24        }
25
26        return maxLen;
27    }
28}