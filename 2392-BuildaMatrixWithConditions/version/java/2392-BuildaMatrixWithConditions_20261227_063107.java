// Last updated: 12/27/2026, 6:31:07 AM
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
30        List<Integer> row = topSort(k, rowAdj);
31        List<Integer> col = topSort(k, colAdj);
32
33        if(row.isEmpty() || col.isEmpty()) return new int[][] {};
34
35        int[] rowPos = new int[k+1];
36        int[] colPos = new int[k+1];
37
38        for(int i = 0; i < k; i++) {
39            rowPos[row.get(i)] = i;
40            colPos[col.get(i)] = i;
41        }
42
43        int[][] ans = new int[k][k];
44        for(int i = 1; i <= k; i++) {
45            int currRow = rowPos[i];
46            int currCol = colPos[i];
47
48            ans[currRow][currCol] = i;
49        }
50
51        return ans;
52    }
53
54    public static List<Integer> topSort(int k, List<List<Integer>> adj) {
55        int[] inDegree = new int[k+1];
56        for(int u = 1; u <= k; u++) {
57            for(int v : adj.get(u)) {
58                inDegree[v]++;
59            }
60        }
61
62        Queue<Integer> q = new ArrayDeque<>();
63        for (int i = 1; i <= k; i++) {
64            if (inDegree[i] == 0) q.offer(i);
65        }
66
67        List<Integer> order = new ArrayList<>();
68        while (!q.isEmpty()) {
69            int u = q.poll();
70            order.add(u);
71
72            for (int v : adj.get(u)) {
73                if (--inDegree[v] == 0) q.offer(v);
74            }
75        }
76
77        return order.size() == k ? order : Collections.emptyList();
78    }
79}