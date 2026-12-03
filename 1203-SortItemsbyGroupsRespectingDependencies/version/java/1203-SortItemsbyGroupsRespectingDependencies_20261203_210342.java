// Last updated: 12/3/2026, 9:03:42 PM
1
2class Solution {
3    public int[] sortItems(int n, int m, int[] group, List<List<Integer>> beforeItems) {
4
5        for(int i = 0; i < n; i++) {
6            if(group[i] == -1) {
7                group[i] = m++;
8            }
9        }
10
11        List<Integer>[] itemGraph = new ArrayList[n];
12        List<Integer>[] groupGraph = new ArrayList[m];
13
14        for(int i = 0; i < n; i++) {
15            itemGraph[i] = new ArrayList<>();
16        }
17
18        for(int i = 0; i < m; i++) {
19            groupGraph[i] = new ArrayList<>();
20        }
21
22        int[] itemIndegree = new int[n];
23        int[] groupIndegree = new int[m];
24
25        for(int i = 0; i < n; i++) {
26            for(int prev : beforeItems.get(i)) {
27
28                if(group[prev] == group[i]) {
29                    itemGraph[prev].add(i);
30                    itemIndegree[i]++;
31                } else {
32                    groupGraph[group[prev]].add(group[i]);
33                    groupIndegree[group[i]]++;
34                }
35            }
36        }
37
38        List<Integer> itemOrder = topoSort(itemGraph, itemIndegree, n);
39
40        if(itemOrder.size() != n) {
41            return new int[0];
42        }
43
44        List<Integer> groupOrder = topoSort(groupGraph, groupIndegree, m);
45
46        if(groupOrder.size() != m) {
47            return new int[0];
48        }
49
50        List<Integer>[] groupedItems = new ArrayList[m];
51
52        for(int i = 0; i < m; i++) {
53            groupedItems[i] = new ArrayList<>();
54        }
55
56        for(int item : itemOrder) {
57            groupedItems[group[item]].add(item);
58        }
59
60        int[] ans = new int[n];
61        int idx = 0;
62
63        for(int gr : groupOrder) {
64            for(int item : groupedItems[gr]) {
65                ans[idx++] = item;
66            }
67        }
68
69        return ans;
70    }
71
72    private List<Integer> topoSort(List<Integer>[] graph, int[] indegree, int n) {
73
74        Queue<Integer> q = new LinkedList<>();
75
76        for(int i = 0; i < n; i++) {
77            if(indegree[i] == 0) {
78                q.offer(i);
79            }
80        }
81
82        List<Integer> order = new ArrayList<>();
83
84        while(!q.isEmpty()) {
85            int node = q.poll();
86            order.add(node);
87
88            for(int next : graph[node]) {
89                indegree[next]--;
90
91                if(indegree[next] == 0) {
92                    q.offer(next);
93                }
94            }
95        }
96
97        return order;
98    }
99}