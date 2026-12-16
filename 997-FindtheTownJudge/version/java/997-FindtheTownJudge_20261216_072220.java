// Last updated: 12/16/2026, 7:22:20 AM
1class Solution {
2    public int findJudge(int n, int[][] trust) {
3        int m = trust.length;
4
5        boolean[][] temp = new boolean[n+1][n+1];
6
7        for(int i = 0; i < m; i++){
8            int u = trust[i][0];
9            int v = trust[i][1];
10
11            temp[u][v] = true; 
12        }
13
14        for(int i = 1; i <= n; i++) {
15            int count = 0;
16            for(int j = 1; j <= n; j++) {
17                if(i != j && (temp[i][j] || !temp[j][i])) continue;
18
19                count++;
20            }
21
22            if(count == n) return i; 
23        }
24
25        return -1;
26    }
27}