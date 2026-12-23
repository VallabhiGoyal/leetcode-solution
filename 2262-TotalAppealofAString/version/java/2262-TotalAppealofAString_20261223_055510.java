// Last updated: 12/23/2026, 5:55:10 AM
1class Solution {
2    public long appealSum(String s) {
3        int n = s.length();
4
5        long ans = 0;
6
7        long[] prev = new long[26];
8        Arrays.fill(prev, -1);
9
10        for(int i = 0; i < n; i++) {
11            int ch = s.charAt(i) - 'a';
12
13            ans += (i-prev[ch]) * (n-i);
14
15            prev[ch] = i;
16        }
17
18        return ans;
19    }
20}