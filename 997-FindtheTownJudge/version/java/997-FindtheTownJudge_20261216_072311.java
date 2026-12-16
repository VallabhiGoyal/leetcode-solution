// Last updated: 12/16/2026, 7:23:11 AM
1class Solution {
2    public int findJudge(int n, int[][] trust) {
3        int[] indegree = new int[n+1];
4        int[] outdegree = new int[n+1];
5
6        for(int[] edge : trust){
7            int from = edge[0];
8            int to = edge[1];
9
10            indegree[to]++;
11            outdegree[from]++;
12        }
13
14        for(int i = 1; i <= n; i++){
15            if(indegree[i] == n-1 && outdegree[i] == 0){
16                return i;
17            }
18        }
19
20        return -1;
21    }
22}