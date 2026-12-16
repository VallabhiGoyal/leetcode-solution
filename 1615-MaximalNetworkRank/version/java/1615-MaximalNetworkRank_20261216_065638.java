// Last updated: 12/16/2026, 6:56:38 AM
1class Solution {
2    public int maximalNetworkRank(int n, int[][] roads) {
3        int m = roads.length;
4
5        Map<Integer, List<Integer>> map = new HashMap<>();
6
7        for(int i = 0; i < m; i++) {
8            int u = roads[i][0];
9            int v = roads[i][1];
10
11            map.computeIfAbsent(u, k -> new ArrayList<>()).add(v);
12            map.computeIfAbsent(v, k -> new ArrayList<>()).add(u);
13        }
14
15        int maxRank = 0;
16
17        for(int i = 0; i < n; i++) {
18            for(int j = i + 1; j < n; j++) {
19
20                int degree1 = map.getOrDefault(i, new ArrayList<>()).size();
21                int degree2 = map.getOrDefault(j, new ArrayList<>()).size();
22
23                int rank = degree1 + degree2;
24
25                if(map.containsKey(i) && map.get(i).contains(j)) {
26                    rank--;
27                }
28
29                maxRank = Math.max(maxRank, rank);
30            }
31        }
32
33        return maxRank;
34    }
35}