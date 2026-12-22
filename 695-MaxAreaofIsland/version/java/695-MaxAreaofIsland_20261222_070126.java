// Last updated: 12/22/2026, 7:01:26 AM
1class Solution {
2    public int maxAreaOfIsland(int[][] grid) {
3        int m = grid.length;
4        int n = grid[0].length;
5
6        int maxArea = 0;
7        for(int i = 0; i<m; i++) {
8            for(int j = 0; j<n; j++) {
9                if(grid[i][j] == 0) continue;
10
11                int area = 0;
12                Stack<int[]> stack = new Stack<>();
13                grid[i][j] = 0;
14                stack.push(new int[]{i, j});
15
16                while(!stack.isEmpty()) {
17                    int[] curr = stack.pop();
18                    area++;
19                    int tempi = curr[0];
20                    int tempj = curr[1];
21
22                    if(tempi > 0 && grid[tempi-1][tempj] == 1) {
23                        grid[tempi-1][tempj] = 0;
24                        stack.push(new int[] {tempi-1, tempj});
25                    }
26
27                    if(tempj > 0 && grid[tempi][tempj-1] == 1) {
28                        grid[tempi][tempj-1] = 0;
29                        stack.push(new int[] {tempi, tempj-1});
30                    }
31
32                    if(tempi+1 < m && grid[tempi+1][tempj] == 1) {
33                        grid[tempi+1][tempj] = 0;
34                        stack.push(new int[] {tempi+1, tempj});
35                    }
36
37                    if(tempj+1 < n && grid[tempi][tempj+1] == 1) {
38                        grid[tempi][tempj+1] = 0;
39                        stack.push(new int[] {tempi, tempj+1});
40                    }
41                }
42
43                maxArea = Math.max(maxArea, area);
44            }
45        }
46
47        return maxArea;
48    }
49}