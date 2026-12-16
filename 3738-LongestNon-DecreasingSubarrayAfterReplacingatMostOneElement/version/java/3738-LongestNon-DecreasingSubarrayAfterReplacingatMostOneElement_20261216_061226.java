// Last updated: 12/16/2026, 6:12:26 AM
1class Solution {
2    public int longestSubarray(int[] nums) {
3        int n = nums.length;
4
5        int[] left = new int[n];
6        int[] right = new int[n];
7
8        Arrays.fill(left, 1);
9        Arrays.fill(right, 1);
10
11        int ans = 1;
12
13        for(int i = 1; i < n; i++) {
14            if(nums[i] >= nums[i - 1]) {
15                left[i] = left[i - 1] + 1;
16                ans = Math.max(ans, left[i]);
17            }
18        }
19
20        for(int i = n - 2; i >= 0; i--) {
21            if(nums[i] <= nums[i + 1]) {
22                right[i] = right[i + 1] + 1;
23            }
24        }
25
26        for(int i = 0; i < n; i++) {
27            int a = (i > 0) ? left[i - 1] : 0;
28            int b = (i < n - 1) ? right[i + 1] : 0;
29
30            if(i > 0 && i < n - 1 && nums[i - 1] > nums[i + 1]) {
31                ans = Math.max(ans, Math.max(a + 1, b + 1));
32            } else {
33                ans = Math.max(ans, a + b + 1);
34            }
35        }
36
37        return ans;
38    }
39}