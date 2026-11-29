// Last updated: 11/29/2026, 9:13:06 AM
1class Solution {
2    public long maxRevenue(int[] positions, int[] revenue, int gap, int boost) {
3        int n = positions.length;
4        if (n == 0)
5            return 0;
6
7        long[] pref = new long[n+1];
8        for (int i = 1; i <= n; i++) {
9            long skip = 0;
10            if (i > 0) {
11                skip = pref[i - 1];
12            }
13
14            int prev = findPrev(positions, i-1, gap);
15
16            long take = revenue[i-1];
17            if (prev >= 0 && prev < n) {
18                take += pref[prev+1];
19            }
20
21            pref[i] = Math.max(take, skip);
22        }
23
24        long[] suff = new long[n+1];
25        for (int i = n - 1; i >= 0; i--) {
26            long skip = 0;
27            if (i + 1 < n) {
28                skip = suff[i + 1];
29            }
30
31            int next = findNext(positions, i, gap);
32
33            long take = revenue[i];
34            if (next < n && next >= 0) {
35                take += suff[next];
36            }
37
38            suff[i] = Math.max(take, skip);
39        }
40
41        long ans = pref[n];
42
43        for(int i = 0; i < n; i++){
44            int left = findPrev(positions, i, 2 * gap);
45            int right = findNext(positions, i, 2 * gap);
46
47            long temp1 = pref[left + 1];
48            long temp2 = suff[right];
49                        
50            long total = temp1 + temp2 + (long)boost * revenue[i];
51            ans = Math.max(ans, total);
52        }
53
54        return ans;
55    }
56
57    public int findPrev(int[] positions, int i, int gap) {
58        int low = 0;
59        int high = i - 1;
60        int ans = -1;
61
62        while (low <= high) {
63            int mid = low + (high - low) / 2;
64            if (positions[i] - positions[mid] >= gap) {
65                ans = mid;
66                low = mid + 1;
67            } else {
68                high = mid - 1;
69            }
70        }
71
72        return ans;
73    }
74
75    public int findNext(int[] positions, int i, int gap) {
76        int low = i + 1;
77        int high = positions.length - 1;
78        int ans = positions.length;
79
80        while (low <= high) {
81            int mid = low + (high - low) / 2;
82
83            if (positions[mid] - positions[i] >= gap) {
84                ans = mid;
85                high = mid - 1;
86            } else {
87                low = mid + 1;
88            }
89        }
90
91        return ans;
92    }
93}