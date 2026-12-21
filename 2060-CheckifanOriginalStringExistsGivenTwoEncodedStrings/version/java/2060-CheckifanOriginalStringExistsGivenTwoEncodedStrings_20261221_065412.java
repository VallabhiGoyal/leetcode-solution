// Last updated: 12/21/2026, 6:54:12 AM
1class Solution {
2    Map<String, Boolean> memo = new HashMap<>();
3
4    public boolean possiblyEquals(String s1, String s2) {
5        return solve(0, 0, 0, s1, s2);
6    }
7
8    boolean solve(int i, int j, int diff, String s1, String s2) {
9        if (i == s1.length() && j == s2.length()) {
10            return diff == 0;
11        }
12
13        String key = i + "," + j + "," + diff;
14
15        if (memo.containsKey(key)) {
16            return memo.get(key);
17        }
18
19        boolean ans = false;
20
21        int num = 0;
22        for (int k = i; k < Math.min(i + 3, s1.length()); k++) {
23            if (!Character.isDigit(s1.charAt(k))) {
24                break;
25            }
26
27            num = num * 10 + (s1.charAt(k) - '0');
28
29            if (solve(k + 1, j, diff + num, s1, s2)) {
30                return memo.put(key, true) != null || true;
31            }
32        }
33
34        num = 0;
35        for (int k = j; k < Math.min(j + 3, s2.length()); k++) {
36            if (!Character.isDigit(s2.charAt(k))) {
37                break;
38            }
39
40            num = num * 10 + (s2.charAt(k) - '0');
41
42            if (solve(i, k + 1, diff - num, s1, s2)) {
43                return memo.put(key, true) != null || true;
44            }
45        }
46
47        if (diff > 0 && j < s2.length() &&
48            Character.isLetter(s2.charAt(j))) {
49
50            if (solve(i, j + 1, diff - 1, s1, s2)) {
51                memo.put(key, true);
52                return true;
53            }
54        }
55
56        if (diff < 0 && i < s1.length() &&
57            Character.isLetter(s1.charAt(i))) {
58
59            if (solve(i + 1, j, diff + 1, s1, s2)) {
60                memo.put(key, true);
61                return true;
62            }
63        }
64
65        if (diff == 0 && i < s1.length() && j < s2.length() &&
66            Character.isLetter(s1.charAt(i)) &&
67            Character.isLetter(s2.charAt(j)) &&
68            s1.charAt(i) == s2.charAt(j)) {
69
70            if (solve(i + 1, j + 1, 0, s1, s2)) {
71                memo.put(key, true);
72                return true;
73            }
74        }
75
76        memo.put(key, false);
77        return false;
78    }
79}