// Last updated: 12/27/2026, 6:29:18 AM
1class Solution {
2    public int[][] buildMatrix(int k, int[][] rowConditions, int[][] colConditions) {
3        int n = rowConditions.length;
4        int m = colConditions.length;
5
6        List<List<Integer>> rowAdj = new ArrayList<>();
7        for(int i = 0; i<=k; i++) {
8            rowAdj.add(new ArrayList<>());
9        }
10
11        for(int i = 0; i<n; i++) {
12            int above = rowConditions[i][0];
13            int below = rowConditions[i][1];
14
15            rowAdj.get(above).add(below);
16        }
17
18        List<List<Integer>> colAdj = new ArrayList<>();
19        for(int i = 0; i<=k; i++) {
20            colAdj.add(new ArrayList<>());
21        }
22
23        for(int i = 0; i<m; i++) {
24            int left = colConditions[i][0];
25            int right = colConditions[i][1];
26
27            colAdj.get(left).add(right);
28        }
29
30        Map<Integer, Integer> row = topSort(k, rowAdj);
31        Map<Integer, Integer> col = topSort(k, colAdj);
32        
33        if(row.isEmpty() || col.isEmpty()) return new int[][] {};
34
35        int[][] ans = new int[k][k];
36        for(int i = 1; i <= k; i++) {
37            int currRow = row.get(i);
38            int currCol = col.get(i);
39
40            ans[currRow][currCol] = i;
41        }
42
43        return ans;
44    }
45
46    public static Map<Integer, Integer> topSort(int k, List<List<Integer>> adj) {
47        int[] inDegree = new int[k+1];
48        for(int u = 1; u <= k; u++) {
49            for(int v : adj.get(u)) {
50                inDegree[v]++;
51            }
52        }
53
54        Queue<Integer> q = new ArrayDeque<>();
55        for (int i = 1; i <= k; i++) {
56            if (inDegree[i] == 0) q.offer(i);
57        }
58
59        Map<Integer, Integer> order = new HashMap<>();
60        int idx = 0;
61        while (!q.isEmpty()) {
62            int u = q.poll();
63            order.put(u, idx++);
64            for (int v : adj.get(u)) {
65                if (--inDegree[v] == 0) q.offer(v);
66            }
67        }
68
69        return order.size() == k ? order : Collections.emptyMap();
70    }
71}