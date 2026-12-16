// Last updated: 12/16/2026, 7:13:15 AM
1class Solution {
2    public int findCenter(int[][] edges) {
3        int a = edges[0][0];
4        int b = edges[0][1];
5        if(edges[1][0] == a || edges[1][1] == a){
6            return a;
7        }else{
8            return b;
9        }
10    }
11}