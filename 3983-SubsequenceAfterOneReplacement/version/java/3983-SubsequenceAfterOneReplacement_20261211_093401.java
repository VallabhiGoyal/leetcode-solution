// Last updated: 12/11/2026, 9:34:01 AM
1class Solution {
2    public boolean canMakeSubsequence(String s, String t) {
3        int m = s.length();
4        int n = t.length();
5
6        if (m > n + 1) return false;
7
8        int[] prefix = new int[n + 1];
9        int[] suffix = new int[n + 1];
10
11        int i = 0;
12        int j = 0;
13
14        while (i < m && j < n) {
15            prefix[j + 1] = prefix[j];
16
17            if (s.charAt(i) == t.charAt(j)) {
18                i++;
19                prefix[j + 1]++;
20            }
21            j++;
22        }
23
24        if (i == m) return true;
25
26        i = m - 1;
27        j = n - 1;
28
29        while (i >= 0 && j >= 0) {
30            suffix[j] = suffix[j + 1];
31
32            if (s.charAt(i) == t.charAt(j)) {
33                i--;
34                suffix[j]++;
35            }
36            j--;
37        }
38
39        for (i = 0; i < n; i++) {
40            if (prefix[i] + suffix[i + 1] >= m - 1) {
41                return true;
42            }
43        }
44
45        return false;
46    }
47}
48