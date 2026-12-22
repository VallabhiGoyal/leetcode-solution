// Last updated: 12/22/2026, 8:41:55 AM
1class Solution {
2    public int[][] updateMatrix(int[][] mat) {
3        int m = mat.length;
4        int n = mat[0].length;
5
6        int[][] ans = new int[m][n];
7        Queue<int[]> q = new LinkedList<>();
8
9        for (int i = 0; i < m; i++) {
10            for (int j = 0; j < n; j++) {
11                if (mat[i][j] == 0) {
12                    ans[i][j] = 0;
13                    q.offer(new int[]{i, j});
14                } else {
15                    ans[i][j] = Integer.MAX_VALUE;
16                }
17            }
18        }
19
20        int[][] dirs = {{-1, 0}, {1, 0}, {0, -1}, {0, 1}};
21
22        while (!q.isEmpty()) {
23            int[] curr = q.poll();
24            int i = curr[0];
25            int j = curr[1];
26
27            for (int[] d : dirs) {
28                int ni = i + d[0];
29                int nj = j + d[1];
30
31                if (ni >= 0 && ni < m && nj >= 0 && nj < n
32                    && ans[ni][nj] > ans[i][j] + 1) {
33
34                    ans[ni][nj] = ans[i][j] + 1;
35                    q.offer(new int[]{ni, nj});
36                }
37            }
38        }
39
40        return ans;
41    }
42}