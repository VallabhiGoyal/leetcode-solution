// Last updated: 12/27/2026, 8:57:44 AM
1class Solution {
2    public int numBusesToDestination(int[][] routes, int source, int target) {
3        int n = routes.length;
4
5        if (source == target)
6            return 0;
7
8        Map<Integer, List<Integer>> map = new HashMap<>();
9        for (int i = 0; i < n; i++) {
10            for (int j = 0; j < routes[i].length; j++) {
11                int stop = routes[i][j];
12
13                map.putIfAbsent(stop, new ArrayList<>());
14                map.get(stop).add(i);
15            }
16        }
17
18        boolean[] visitedBus = new boolean[n];
19        Set<Integer> visitedStop = new HashSet<>();
20
21        Queue<Integer> queue = new LinkedList<>();
22        queue.add(source);
23        visitedStop.add(source);
24
25        int steps = 0;
26
27        while (!queue.isEmpty()) {
28            int size = queue.size();
29            steps++;
30
31            while (size-- > 0) {
32                int stop = queue.poll();
33
34                List<Integer> busesAtStop = map.get(stop);
35                if (busesAtStop == null) continue;
36
37                for (int currBus : busesAtStop) {
38                    if (visitedBus[currBus]) continue;
39                    visitedBus[currBus] = true;
40
41                    for (int nextStop : routes[currBus]) {
42                        if (nextStop == target)
43                            return steps;
44
45                        if (visitedStop.add(nextStop)) {
46                            queue.add(nextStop);
47                        }
48                    }
49                }
50            }
51        }
52
53        return -1;
54    }
55}