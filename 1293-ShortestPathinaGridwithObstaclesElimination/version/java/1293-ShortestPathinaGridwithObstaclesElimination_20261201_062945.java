// Last updated: 12/1/2026, 6:29:45 AM
1class Solution {
2    public int shortestPath(int[][] grid, int k) {
3        int m = grid.length;
4        int n = grid[0].length;
5
6        int[][] health = new int[m][n];
7        for (int[] row : health) {
8            Arrays.fill(row, -1);
9        }
10
11        Queue<int[]> queue = new LinkedList<>();
12        int initialK = k - grid[0][0];
13
14        health[0][0] = initialK;
15        queue.add(new int[] { 0, 0, initialK });
16
17        int steps = 0;
18
19        while (!queue.isEmpty()) {
20            int size = queue.size();
21
22            while (size-- > 0) {
23                int[] curr = queue.poll();
24                int i = curr[0];
25                int j = curr[1];
26                int rem = curr[2];
27
28                if (i == m - 1 && j == n - 1)
29                    return steps;
30
31                if (i > 0) {
32                    int newK = rem - grid[i - 1][j];
33                    if (newK >= 0 && health[i - 1][j] < newK) {
34                        health[i - 1][j] = newK;
35                        queue.add(new int[] { i - 1, j, newK });
36                    }
37                }
38
39                if (j > 0) {
40                    int newK = rem - grid[i][j - 1];
41                    if (newK >= 0 && health[i][j - 1] < newK) {
42                        health[i][j - 1] = newK;
43                        queue.add(new int[] { i, j - 1, newK });
44                    }
45                }
46
47                if (i + 1 < m) {
48                    int newK = rem - grid[i + 1][j];
49                    if (newK >= 0 && health[i + 1][j] < newK) {
50                        health[i + 1][j] = newK;
51                        queue.add(new int[] { i + 1, j, newK });
52                    }
53                }
54
55                if (j + 1 < n) {
56                    int newK = rem - grid[i][j + 1];
57                    if (newK >= 0 && health[i][j + 1] < newK) {
58                        health[i][j + 1] = newK;
59                        queue.add(new int[] { i, j + 1, newK });
60                    }
61                }
62            }
63
64            steps++;
65        }
66
67        return -1;
68    }
69}