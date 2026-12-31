// Last updated: 12/31/2026, 7:58:09 AM
1class Solution {
2    public int maximumDetonation(int[][] bombs) {
3        int n = bombs.length;
4
5        int[][] graph = new int[n][n];
6
7        for (int i = 0; i < n; i++) {
8            int xi = bombs[i][0];
9            int yi = bombs[i][1];
10            int ri = bombs[i][2];
11
12            for (int j = 0; j < n; j++) {
13                if (i == j)
14                    continue;
15
16                int xj = bombs[j][0];
17                int yj = bombs[j][1];
18
19                double dist = Math.pow( (xi - xj), 2) + Math.pow((yi - yj), 2);
20                if (dist <= Math.pow(ri, 2)) {
21                    graph[i][j] = 1;
22                }
23            }
24        }
25
26        int max = 0;
27        for (int i = 0; i < n; i++) {
28            boolean[] visited = new boolean[n];
29
30            Stack<Integer> stack = new Stack<>();
31            stack.push(i);
32            int curr = 1;
33            visited[i] = true;
34            while (!stack.isEmpty()) {
35                int currBomb = stack.pop();
36
37                for (int j = 0; j < n; j++) {
38                    if (graph[currBomb][j] == 1 && !visited[j]) {
39                        stack.push(j);
40                        curr++;
41                        visited[j] = true;
42                    }
43                }
44            }
45
46            max = Math.max(max, curr);
47        }
48
49        return max;
50    }
51}