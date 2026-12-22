// Last updated: 12/22/2026, 7:27:19 AM
1class Solution {
2    public int shortestPathBinaryMatrix(int[][] grid) {
3        int n = grid.length;
4
5        if(grid[0][0] == 1 || grid[n-1][n-1] == 1) return -1;
6
7        int[][] temp = new int[n][n];
8        for(int[] row : temp) {
9            Arrays.fill(row, Integer.MAX_VALUE);
10        }
11        temp[0][0] = 1;
12
13        int i = 0;
14        int j = 0;
15
16        Queue<int[]> queue = new LinkedList<>();
17        queue.add(new int[]{0, 0});
18
19        while(!queue.isEmpty()) {
20            int[] curr = queue.poll();
21            int tempi = curr[0];
22            int tempj = curr[1];
23
24            //top
25            if(tempi > 0 && grid[tempi-1][tempj] == 0 && temp[tempi][tempj] + 1 < temp[tempi-1][tempj]) {
26                temp[tempi-1][tempj] = temp[tempi][tempj]+1;
27                queue.add(new int[]{tempi-1, tempj});
28            }
29            
30            //top-left
31            if(tempi > 0 && tempj > 0 && grid[tempi-1][tempj-1] == 0 && temp[tempi][tempj] + 1 < temp[tempi-1][tempj-1]) {
32                temp[tempi-1][tempj-1] = temp[tempi][tempj]+1;
33                queue.add(new int[]{tempi-1, tempj-1});
34            }
35
36            //left
37            if(tempj > 0 && grid[tempi][tempj-1] == 0 && temp[tempi][tempj] + 1 < temp[tempi][tempj-1]) {
38                temp[tempi][tempj-1] = temp[tempi][tempj]+1;
39                queue.add(new int[]{tempi, tempj-1});
40            }
41
42            //down-left
43            if(tempi+1 < n && tempj > 0 && grid[tempi+1][tempj-1] == 0 && temp[tempi][tempj] + 1 < temp[tempi+1][tempj-1]) {
44                temp[tempi+1][tempj-1] = temp[tempi][tempj]+1;
45                queue.add(new int[]{tempi+1, tempj-1});
46            }
47
48            //down
49            if(tempi+1 < n && grid[tempi+1][tempj] == 0 && temp[tempi][tempj] + 1 < temp[tempi+1][tempj]) {
50                temp[tempi+1][tempj] = temp[tempi][tempj]+1;
51                queue.add(new int[]{tempi+1, tempj});
52            }
53
54            //down-right
55            if(tempi+1 < n && tempj + 1 < n && grid[tempi+1][tempj+1] == 0 && temp[tempi][tempj] + 1 < temp[tempi+1][tempj+1]) {
56                temp[tempi+1][tempj+1] = temp[tempi][tempj]+1;
57                queue.add(new int[]{tempi+1, tempj+1});
58            }
59
60            //right
61            if(tempj+1 < n && grid[tempi][tempj+1] == 0 && temp[tempi][tempj] + 1 < temp[tempi][tempj+1]) {
62                temp[tempi][tempj+1] = temp[tempi][tempj]+1;
63                queue.add(new int[]{tempi, tempj+1});
64            }
65
66            //right-up
67            if(tempi > 0 && tempj+1 < n && grid[tempi-1][tempj+1] == 0 && temp[tempi][tempj] + 1 < temp[tempi-1][tempj+1]) {
68                temp[tempi-1][tempj+1] = temp[tempi][tempj]+1;
69                queue.add(new int[]{tempi-1, tempj+1});
70            }
71        }
72
73        return temp[n-1][n-1] == Integer.MAX_VALUE ? -1 : temp[n-1][n-1];
74    }
75}