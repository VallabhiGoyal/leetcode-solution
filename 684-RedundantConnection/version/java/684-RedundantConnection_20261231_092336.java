// Last updated: 12/31/2026, 9:23:36 AM
1class Solution {
2    int[] parent;
3
4    public int[] findRedundantConnection(int[][] edges) {
5        int n = edges.length;
6        parent = new int[n + 1];
7        for (int i = 1; i <= n; i++) {
8            parent[i] = i;
9        }
10        for (int[] edge : edges) {
11            int u = edge[0];
12            int v = edge[1];
13            int parU = find(u);
14            int parV = find(v);
15            if (parU == parV)
16                return edge;
17            else
18                parent[parU] = parV;
19        }
20        return new int[0];
21    }
22
23    public int find(int x) {
24        if (parent[x] == x)
25            return x;
26        else
27            return find(parent[x]);
28    }
29}