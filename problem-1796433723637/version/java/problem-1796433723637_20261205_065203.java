// Last updated: 12/5/2026, 6:52:03 AM
1class Solution {
2    public int[] countVisitedNodes(List<Integer> edges) {
3        int n = edges.size();
4
5        int[] indegree = new int[n];
6        int[] ans = new int[n];
7
8        Queue<Integer> q = new LinkedList<>();
9        List<Integer> order = new ArrayList<>();
10
11        for(int i = 0; i < n; i++) {
12            indegree[edges.get(i)]++;
13        }
14
15        for(int i = 0; i < n; i++) {
16            if(indegree[i] == 0) {
17                q.offer(i);
18            }
19        }
20
21        while(!q.isEmpty()) {
22            int u = q.poll();
23            order.add(u);
24
25            int v = edges.get(u);
26            indegree[v]--;
27
28            if(indegree[v] == 0) {
29                q.offer(v);
30            }
31        }
32
33        boolean[] visited = new boolean[n];
34
35        for(int i = 0; i < n; i++) {
36            if(indegree[i] > 0 && !visited[i]) {
37                List<Integer> cycle = new ArrayList<>();
38                int curr = i;
39
40                while(!visited[curr]) {
41                    visited[curr] = true;
42                    cycle.add(curr);
43                    curr = edges.get(curr);
44                }
45
46                int size = cycle.size();
47
48                for(int node : cycle) {
49                    ans[node] = size;
50                }
51            }
52        }
53
54        for(int i = order.size() - 1; i >= 0; i--) {
55            int u = order.get(i);
56            ans[u] = ans[edges.get(u)] + 1;
57        }
58
59        return ans;
60    }
61}