// Last updated: 12/9/2026, 2:58:41 PM
1class Solution {
2    public boolean matchReplacement(String s, String sub, char[][] mappings) {
3        boolean[][] map = new boolean[128][128];
4
5        for (char[] arr : mappings) {
6            map[arr[0]][arr[1]] = true;
7        }
8
9        int n = s.length();
10        int m = sub.length();
11
12        for (int i = 0; i <= n - m; i++) {
13            boolean flag = true;
14
15            for (int j = 0; j < m; j++) {
16                char a = sub.charAt(j);
17                char b = s.charAt(i + j);
18
19                if (a != b && !map[a][b]) {
20                    flag = false;
21                    break;
22                }
23            }
24
25            if (flag) {
26                return true;
27            }
28        }
29
30        return false;
31    }
32}