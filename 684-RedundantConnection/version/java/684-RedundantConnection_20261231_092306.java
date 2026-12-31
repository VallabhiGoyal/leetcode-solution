// Last updated: 12/31/2026, 9:23:06 AM
1class Solution {
2    public int[] findRedundantConnection(int[][] edges) {
3        int n = edges.length;
4
5        Map<Integer, List<Integer>> map = new HashMap<>();
6
7        for(int i = 0; i < n; i++) {
8            int u = edges[i][0];
9            int v = edges[i][1];
10
11            Queue<Integer> queue = new LinkedList<>();
12            Set<Integer> visited = new HashSet<>();
13
14            queue.add(u);
15            visited.add(u);
16
17            while(!queue.isEmpty()) {
18                int curr = queue.poll();
19
20                if(curr == v) {
21                    return new int[] {u, v};
22                }
23
24                for(int node : map.getOrDefault(curr, new ArrayList<>())) {
25                    if(!visited.contains(node)) {
26                        visited.add(node);
27                        queue.add(node);
28                    }
29                }
30            }
31
32            map.computeIfAbsent(u, k -> new ArrayList<>()).add(v);
33            map.computeIfAbsent(v, k -> new ArrayList<>()).add(u);
34        }
35
36        return new int[] {};
37    }
38}