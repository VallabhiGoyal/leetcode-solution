// Last updated: 12/22/2026, 7:03:05 AM
1class Solution {
2    public int maxAreaOfIsland(int[][] grid) {
3        int maxArea = 0;
4
5        for (int row = 0; row < grid.length; row++) {
6            for (int col = 0; col < grid[0].length; col++) {
7                if (grid[row][col] == 1) {                      
8                    maxArea = Math.max(maxArea, area(grid, row, col));
9                }
10            }
11        }
12        return maxArea;
13    }
14
15    private int area(int[][] grid, int row, int col) {
16        if (row < 0 || row >= grid.length || col < 0 || col >= grid[0].length) {
17            return 0;                                           
18        }
19        if (grid[row][col] != 1) {
20            return 0;                                          
21        }
22
23        grid[row][col] = 0;                                     
24
25        return 1 + area(grid, row + 1, col) + area(grid, row - 1, col) 
26        + area(grid, row, col + 1) + area(grid, row, col - 1);
27    }
28}