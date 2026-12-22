// Last updated: 12/22/2026, 7:28:14 AM
1class Solution {
2    public int shortestPathBinaryMatrix(int[][] grid) {
3        int n = grid.length;
4
5        if (grid[0][0] != 0 || grid[n - 1][n - 1] != 0) {
6            return -1;
7        }
8
9        if (n == 1) return 1;
10
11        int[] dr = {-1, -1, -1, 0, 0, 1, 1, 1};
12        int[] dc = {-1, 0, 1, -1, 1, -1, 0, 1};
13
14        int[] queue = new int[n * n];
15        int head = 0, tail = 0;
16
17        queue[tail++] = 0;
18        grid[0][0] = 1;
19
20        int distance = 1;
21
22        while (head < tail) {
23            int size = tail - head;
24
25            while (size-- > 0) {
26                int pos = queue[head++];
27
28                int r = pos / n;
29                int c = pos % n;
30
31                if (r == n - 1 && c == n - 1) {
32                    return distance;
33                }
34
35                for (int d = 0; d < 8; d++) {
36                    int nr = r + dr[d];
37                    int nc = c + dc[d];
38
39                    if (nr >= 0 && nr < n &&
40                        nc >= 0 && nc < n &&
41                        grid[nr][nc] == 0) {
42
43                        grid[nr][nc] = 1;
44                        queue[tail++] = nr * n + nc;
45                    }
46                }
47            }
48
49            distance++;
50        }
51
52        return -1;
53    }
54}