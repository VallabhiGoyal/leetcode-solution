// Last updated: 12/16/2026, 7:11:45 AM
1class Solution {
2    public int findCenter(int[][] edges) {
3        int m = edges.length;
4
5        Map<Integer, Integer> map = new HashMap<>();
6
7        for(int i = 0; i<m; i++) {
8            map.merge(edges[i][0], 1, Integer::sum);
9            map.merge(edges[i][1], 1, Integer::sum);
10        }
11
12        int n = map.size();
13        for(int key : map.keySet()) {
14            if(map.get(key) == n-1) return key;
15        }
16
17        return -1;
18    }
19}