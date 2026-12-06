// Last updated: 12/6/2026, 7:04:31 AM
1class Solution {
2    public int[][] validArrangement(int[][] pairs) {
3        int n = pairs.length;
4
5        Map<Integer, List<Integer>> map = new HashMap<>();
6        Map<Integer, Integer> degree = new HashMap<>();
7
8        for (int i = 0; i < n; i++) {
9            int start = pairs[i][0];
10            int end = pairs[i][1];
11
12            map.computeIfAbsent(start, k -> new ArrayList<>()).add(end);
13            degree.merge(start, 1, Integer::sum);
14            degree.merge(end, -1, Integer::sum);
15        }
16
17        int start = pairs[0][0];
18
19        for (int key : degree.keySet()) {
20            if (degree.get(key) == 1) {
21                start = key;
22                break;
23            }
24        }
25
26        Stack<Integer> stack = new Stack<>();
27        List<Integer> path = new ArrayList<>();
28
29        stack.push(start);
30
31        while (!stack.isEmpty()) {
32            int node = stack.peek();
33
34            if (map.containsKey(node) && !map.get(node).isEmpty()) {
35                List<Integer> list = map.get(node);
36
37                int curr = list.remove(list.size() - 1);
38                stack.push(curr);
39            } else {
40                path.add(stack.pop());
41            }
42        }
43
44        Collections.reverse(path);
45
46        int[][] ans = new int[n][2];
47
48        for(int i = 0; i < n; i++) {
49            ans[i][0] = path.get(i);
50            ans[i][1] = path.get(i + 1);
51        }
52
53        return ans;
54    }
55}