// Last updated: 12/1/2026, 10:39:41 AM
1class Solution {
2    public int minimumVisitedCells(int[][] grid) {
3        int m = grid.length;
4        int n = grid[0].length;
5
6        TreeSet<Integer>[] rowSet = new TreeSet[m];
7        for (int i = 0; i < m; i++) {
8            rowSet[i] = new TreeSet<>();
9        }
10
11        TreeSet<Integer>[] colSet = new TreeSet[n];
12        for (int i = 0; i < n; i++) {
13            colSet[i] = new TreeSet<>();
14        }
15
16        for (int i = 0; i < m; i++) {
17            for (int j = 0; j < n; j++) {
18                rowSet[i].add(j);
19                colSet[j].add(i);
20            }
21        }
22
23        rowSet[0].remove(0);
24        colSet[0].remove(0);
25
26        Queue<int[]> queue = new LinkedList<>();
27        queue.add(new int[] { 0, 0, 1 });
28
29        while (!queue.isEmpty()) {
30            int size = queue.size();
31
32            while (size-- > 0) {
33                int[] curr = queue.poll();
34
35                int nr = curr[0];
36                int nc = curr[1];
37                int steps = curr[2];
38
39                if (nr == m - 1 && nc == n - 1) return steps;
40
41                int endRow = Math.min(m - 1, nr + grid[nr][nc]);
42                Integer i = colSet[nc].ceiling(nr + 1);
43
44                while (i != null && i <= endRow) {
45                    queue.add(new int[] { i, nc, steps + 1 });
46
47                    rowSet[i].remove(nc);
48                    colSet[nc].remove(i);
49
50                    i = colSet[nc].ceiling(nr + 1);
51                }
52
53                int endCol = Math.min(n - 1, nc + grid[nr][nc]);
54                Integer j = rowSet[nr].ceiling(nc + 1);
55
56                while (j != null && j <= endCol) {
57                    queue.add(new int[] { nr, j, steps + 1 });
58
59                    rowSet[nr].remove(j);
60                    colSet[j].remove(nr);
61
62                    j = rowSet[nr].ceiling(nc + 1);
63                }
64            }
65        }
66
67        return -1;
68    }
69}