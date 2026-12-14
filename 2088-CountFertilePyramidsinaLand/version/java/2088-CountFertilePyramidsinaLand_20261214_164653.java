// Last updated: 12/14/2026, 4:46:53 PM
1class Solution {
2    public int countPyramids(int[][] grid) {
3        int m = grid.length;
4        int n = grid[0].length;
5
6        int[][] dp = new int[m][n];
7        int ans = 0;
8
9        for (int i = m - 1; i >= 0; i--) {
10            for (int j = 0; j < n; j++) {
11
12                if (grid[i][j] == 1) {
13                    if (i == m - 1 || j == 0 || j == n - 1) {
14                        dp[i][j] = 1;
15                    } else {
16                        dp[i][j] = 1 + Math.min(
17                            dp[i + 1][j - 1],
18                            Math.min(dp[i + 1][j], dp[i + 1][j + 1])
19                        );
20                    }
21
22                    ans += dp[i][j] - 1;
23                }
24            }
25        }
26
27        for (int i = 0; i < m; i++) {
28            for (int j = 0; j < n; j++) {
29
30                if (grid[i][j] == 1) {
31                    if (i == 0 || j == 0 || j == n - 1) {
32                        dp[i][j] = 1;
33                    } else {
34                        dp[i][j] = 1 + Math.min(
35                            dp[i - 1][j - 1],
36                            Math.min(dp[i - 1][j], dp[i - 1][j + 1])
37                        );
38                    }
39
40                    ans += dp[i][j] - 1;
41                }
42            }
43        }
44
45        return ans;
46    }
47}