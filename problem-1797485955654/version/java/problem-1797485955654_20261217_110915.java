// Last updated: 12/17/2026, 11:09:15 AM
1class Solution {
2    public int longestArithmetic(int[] nums) {
3        int n = nums.length;
4
5        int[] left = new int[n];
6        int[] right = new int[n];
7
8        Arrays.fill(left, 2);
9        Arrays.fill(right, 2);
10
11        left[0] = 1;
12        right[n - 1] = 1;
13
14        for(int i = 1; i < n; i++) {
15            if(i >= 2 && nums[i] - nums[i - 1] == nums[i - 1] - nums[i - 2]) {
16                left[i] = left[i - 1] + 1;
17            }
18        }
19
20        for(int i = n - 2; i >= 0; i--) {
21            if(i + 2 < n && nums[i + 1] - nums[i] == nums[i + 2] - nums[i + 1]) {
22                right[i] = right[i + 1] + 1;
23            }
24        }
25
26        int ans = 3;
27
28        for(int i = 0; i < n; i++) {
29            if(i > 0) {
30                ans = Math.max(ans, left[i - 1] + 1);
31            }
32            if(i + 1 < n) {
33                ans = Math.max(ans, right[i + 1] + 1);
34            }
35
36            if(i > 0 && i < n - 1) {
37                int diff = nums[i + 1] - nums[i - 1];
38
39                if(diff % 2 == 0) {
40                    int d = diff / 2;
41                    int l = 1;
42                    int r = 1;
43
44                    if(i >= 2 && nums[i - 1] - nums[i - 2] == d) {
45                        l = left[i - 1];
46                    }
47                    if(i + 2 < n && nums[i + 2] - nums[i + 1] == d) {
48                        r = right[i + 1];
49                    }
50
51                    ans = Math.max(ans, l + r + 1);
52                }
53            }
54        }
55
56        return Math.min(ans, n);
57    }
58}