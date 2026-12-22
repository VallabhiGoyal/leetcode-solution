// Last updated: 12/22/2026, 10:14:33 AM
1class Solution {
2    public int maxDistance(int[][] grid) {
3        int n = grid.length;
4
5        int[][] temp = new int[n][n];
6        for (int[] row : temp) {
7            Arrays.fill(row, Integer.MAX_VALUE);
8        }
9
10        Queue<int[]> queue = new LinkedList<>();
11
12        for (int i = 0; i < n; i++) {
13            for (int j = 0; j < n; j++) {
14                if (grid[i][j] == 1) {
15                    queue.add(new int[] { i, j, 0 });
16                    temp[i][j] = 0;
17                }
18            }
19        }
20
21        if (queue.size() == 0 || queue.size() == n * n)
22            return -1;
23
24        int max = 0;
25        while (!queue.isEmpty()) {
26            int[] curr = queue.poll();
27            int i = curr[0];
28            int j = curr[1];
29            int dist = curr[2];
30
31            max = Math.max(max, dist);
32            if (i > 0 && grid[i - 1][j] == 0 && dist + 1 < temp[i - 1][j]) {
33                temp[i - 1][j] = dist + 1;
34                queue.add(new int[] { i - 1, j, dist + 1 });
35            }
36
37            if (j > 0 && grid[i][j - 1] == 0 && dist + 1 < temp[i][j - 1]) {
38                temp[i][j - 1] = dist + 1;
39                queue.add(new int[] { i, j - 1, dist + 1 });
40            }
41
42            if (i + 1 < n && grid[i + 1][j] == 0 && dist + 1 < temp[i + 1][j]) {
43                temp[i + 1][j] = dist + 1;
44                queue.add(new int[] { i + 1, j, dist + 1 });
45            }
46
47            if (j + 1 < n && grid[i][j + 1] == 0 && dist + 1 < temp[i][j + 1]) {
48                temp[i][j + 1] = dist + 1;
49                queue.add(new int[] { i, j + 1, dist + 1 });
50            }
51        }
52
53        return max;
54    }
55}