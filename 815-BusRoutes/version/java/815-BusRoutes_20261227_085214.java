// Last updated: 12/27/2026, 8:52:14 AM
1class Solution {
2    public int numBusesToDestination(int[][] routes, int source, int target) {
3        int n = routes.length;
4
5        if (source == target)
6            return 0;
7
8        Map<Integer, List<Integer>> map = new HashMap<>();
9        for (int i = 0; i < n; i++) {
10            int m = routes[i].length;
11
12            for (int j = 0; j < m; j++) {
13                int stop = routes[i][j];
14
15                map.putIfAbsent(stop, new ArrayList<>());
16                map.get(stop).add(i);
17            }
18        }
19
20        boolean[] visitedBus = new boolean[n];
21
22        Queue<int[]> queue = new LinkedList<>();
23        queue.add(new int[] {source, 0});
24
25        while (!queue.isEmpty()) {
26            int[] curr = queue.poll();
27            int stop = curr[0];
28            int steps = curr[1];
29
30            if (stop == target) return steps;
31
32            if (!map.containsKey(stop)) continue;
33
34            for (int i = 0; i < map.get(stop).size(); i++) {
35                int currBus = map.get(stop).get(i);
36
37                if (visitedBus[currBus]) continue;
38                visitedBus[currBus] = true;
39
40                for (int j = 0; j < routes[currBus].length; j++) {
41                    int nextStop = routes[currBus][j];
42
43                    if (nextStop == target) return steps + 1;
44
45                    queue.add(new int[]{nextStop, steps + 1});
46                }
47            }
48        }
49
50        return -1;
51    }
52}