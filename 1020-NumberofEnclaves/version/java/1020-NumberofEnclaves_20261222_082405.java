// Last updated: 12/22/2026, 8:24:05 AM
1class Solution {
2    public int numEnclaves(int[][] grid) {
3        int m = grid.length;
4        int n = grid[0].length;
5
6        Stack<int[]> stack = new Stack<>();
7
8        for (int i = 0; i < m; i++) {
9            if (grid[i][0] == 1) {
10                stack.push(new int[] { i, 0 });
11                grid[i][0] = 0;
12            }
13
14            if (grid[i][n - 1] == 1) {
15                stack.push(new int[] { i, n - 1 });
16                grid[i][n - 1] = 0;
17            }
18        }
19
20        for (int j = 0; j < n; j++) {
21            if (grid[0][j] == 1) {
22                stack.push(new int[] { 0, j });
23                grid[0][j] = 0;
24            }
25
26            if (grid[m - 1][j] == 1) {
27                stack.push(new int[] { m - 1, j });
28                grid[m - 1][j] = 0;
29            }
30        }
31
32        while (!stack.isEmpty()) {
33            int[] curr = stack.pop();
34            int tempi = curr[0];
35            int tempj = curr[1];
36
37            if (tempi > 0 && grid[tempi - 1][tempj] == 1) {
38                stack.push(new int[] { tempi - 1, tempj });
39                grid[tempi - 1][tempj] = 0;
40            }
41
42            if (tempj > 0 && grid[tempi][tempj - 1] == 1) {
43                stack.push(new int[] { tempi, tempj - 1 });
44                grid[tempi][tempj - 1] = 0;
45            }
46
47            if (tempi + 1 < m && grid[tempi + 1][tempj] == 1) {
48                stack.push(new int[] { tempi + 1, tempj });
49                grid[tempi + 1][tempj] = 0;
50            }
51
52            if (tempj + 1 < n && grid[tempi][tempj + 1] == 1) {
53                stack.push(new int[] { tempi, tempj + 1 });
54                grid[tempi][tempj + 1] = 0;
55            }
56        }
57
58        int count = 0;
59        for (int i = 0; i < m; i++) {
60            for (int j = 0; j < n; j++) {
61                if (grid[i][j] == 1)
62                    count++;
63            }
64        }
65
66        return count;
67    }
68}