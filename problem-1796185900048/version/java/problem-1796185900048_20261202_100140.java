// Last updated: 12/2/2026, 10:01:40 AM
1class Solution {
2    public long countPaths(int n, int[][] edges) {
3
4        boolean[] isPrime = new boolean[n + 1];
5
6        for (int i = 1; i <= n; i++) {
7            if (prime(i)) isPrime[i] = true;
8        }
9
10        Map<Integer, List<Integer>> map = new HashMap<>();
11
12        for (int i = 0; i < n - 1; i++) {
13            int u = edges[i][0];
14            int v = edges[i][1];
15
16            map.computeIfAbsent(u, k -> new ArrayList<>()).add(v);
17            map.computeIfAbsent(v, k -> new ArrayList<>()).add(u);
18        }
19
20        int[] componentSize = new int[n + 1];
21
22        boolean[] visited = new boolean[n + 1];
23
24        for (int i = 1; i <= n; i++) {
25            if (!visited[i] && !isPrime[i]) {
26
27                List<Integer> component = new ArrayList<>();
28
29                dfs(i, map, visited, isPrime, component);
30
31                int size = component.size();
32
33                for (int node : component) {
34                    componentSize[node] = size;
35                }
36            }
37        }
38
39        long ans = 0L;
40
41        for (int i = 1; i <= n; i++) {
42
43            if (!isPrime[i]) continue;
44
45            long sum = 0L;
46
47            List<Integer> neighbors = map.get(i);
48
49            for (int neighbor : neighbors) {
50                if (isPrime[neighbor]) continue;
51                
52                long size = componentSize[neighbor];
53                ans += size + size * sum;
54
55                sum += size;
56            }
57        }
58
59        return ans;
60    }
61
62    public void dfs(int node, Map<Integer, List<Integer>> map, boolean[] visited, boolean[] isPrime, List<Integer> component) {
63
64        Stack<Integer> stack = new Stack<>();
65
66        stack.push(node);
67        visited[node] = true;
68        component.add(node);
69
70        while (!stack.isEmpty()) {
71
72            int curr = stack.pop();
73
74            List<Integer> neighbors =
75                map.getOrDefault(curr, Collections.emptyList());
76
77            for (int neighbor : neighbors) {
78
79                if (!visited[neighbor] && !isPrime[neighbor]) {
80
81                    stack.push(neighbor);
82                    visited[neighbor] = true;
83                    component.add(neighbor);
84                }
85            }
86        }
87    }
88
89    public boolean prime(int n) {
90        if (n == 1) return false;
91        if (n == 2) return true;
92        if (n % 2 == 0) return false;
93
94        for (int i = 3; i * i <= n; i += 2) {
95            if (n % i == 0) return false;
96        }
97
98        return true;
99    }
100}