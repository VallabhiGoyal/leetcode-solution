// Last updated: 12/27/2026, 8:54:13 AM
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
22        Set<Integer> visitedStop = new HashSet<>();
23
24        Queue<int[]> queue = new LinkedList<>();
25        queue.add(new int[] { source, 0 });
26        visitedStop.add(source);
27
28        while (!queue.isEmpty()) {
29            int[] curr = queue.poll();
30            int stop = curr[0];
31            int steps = curr[1];
32
33            if (stop == target)
34                return steps;
35
36            if (!map.containsKey(stop))
37                continue;
38
39            for (int i = 0; i < map.get(stop).size(); i++) {
40                int currBus = map.get(stop).get(i);
41
42                if (visitedBus[currBus])
43                    continue;
44                visitedBus[currBus] = true;
45
46                for (int j = 0; j < routes[currBus].length; j++) {
47                    int nextStop = routes[currBus][j];
48
49                    if (nextStop == target)
50                        return steps + 1;
51
52                    if (visitedStop.add(nextStop)) {
53                        queue.add(new int[] { nextStop, steps + 1 });
54                    }
55                }
56            }
57        }
58
59        return -1;
60    }
61}