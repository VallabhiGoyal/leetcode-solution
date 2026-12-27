// Last updated: 12/27/2026, 8:50:32 AM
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
22        //int[] stop, steps
23        Queue<int[]> queue = new LinkedList<>();
24        queue.add(new int[] {source, 0});
25
26        while(!queue.isEmpty()) {
27            int[] curr = queue.poll();
28            int stop = curr[0];
29            int steps = curr[1];
30
31            if(stop == target) return curr[1];
32
33            if(!map.containsKey(stop)) continue;
34
35            for(int i = 0; i < map.get(stop).size(); i++) {
36                int currBus = map.get(stop).get(i);
37
38                if(visitedBus[currBus]) continue;
39                visitedBus[currBus] = true;
40
41                for(int j = 0; j<routes[currBus].length; j++) {
42                    queue.add(new int[]{routes[currBus][j], steps+1});
43                }
44            }
45        }
46
47        return -1;
48    }
49
50}