// Last updated: 12/22/2026, 8:24:57 AM
1class Solution {
2    public int numEnclaves(int[][] grid) {
3        int n = grid.length;
4        int m = grid[0].length;
5        for(int i=0 ; i<n ; i++){
6            if(grid[i][0]==1){
7                dfs(grid , i , 0 , n , m);
8            }
9            if(grid[i][m-1]==1){
10                dfs(grid , i , m-1 , n , m);
11            }
12        }
13        for(int j=0 ; j<m ; j++){
14            if(grid[0][j]==1){
15                dfs(grid , 0 , j , n , m);
16            }
17            if(grid[n-1][j]==1){
18                dfs(grid , n-1 , j , n , m);
19            }
20        }
21        int cnt = 0;
22        for(int i=0 ; i<n ; i++){
23            for(int j=0 ; j<m ; j++){
24                if(grid[i][j] == 1){
25                    cnt++;
26                }
27            }
28        }
29
30        return cnt;
31    }
32
33    public void dfs(int[][] grid , int cr , int cc , int n , int m){
34        if(cr<0 || cr>=n || cc<0 || cc>=m || grid[cr][cc]!=1){
35            return;
36        }
37
38        grid[cr][cc] = 0;
39        dfs(grid , cr+1 , cc , n , m);
40        dfs(grid , cr-1 , cc , n , m);
41        dfs(grid , cr , cc+1 , n , m);
42        dfs(grid , cr , cc-1 , n , m);
43    }
44}