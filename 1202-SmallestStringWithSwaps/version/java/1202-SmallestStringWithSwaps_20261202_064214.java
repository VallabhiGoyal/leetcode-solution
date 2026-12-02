// Last updated: 12/2/2026, 6:42:14 AM
1class Solution {
2    public String smallestStringWithSwaps(String s, List<List<Integer>> pairs) {
3        int n = s.length();
4
5        Map<Integer, List<Integer>> map = new HashMap<>();
6
7        int size = pairs.size();
8        for(int i = 0; i < size; i++) {
9            int u = pairs.get(i).get(0);
10            int v = pairs.get(i).get(1);
11
12            map.computeIfAbsent(u, k -> new ArrayList<>()).add(v);
13            map.computeIfAbsent(v, k -> new ArrayList<>()).add(u);
14        }
15
16        boolean[] visited = new boolean[n];
17        StringBuilder ans = new StringBuilder(s);
18
19        for(int i = 0; i < n; i++) {
20            if(!visited[i]) {
21                List<Integer> component = new ArrayList<>();
22                dfs(i, map, visited, component);
23
24                List<Character> ch = new ArrayList<>();
25
26                for(int j : component) {
27                    ch.add(s.charAt(j));
28                }
29
30                Collections.sort(component);
31                Collections.sort(ch);
32
33                for(int j = 0; j < component.size(); j++) {
34                    ans.setCharAt(component.get(j), ch.get(j));
35                }
36            }
37        }
38
39        return ans.toString();
40    }
41
42    void dfs(int node, Map<Integer, List<Integer>> map, boolean[] visited, List<Integer> component) {
43
44        Stack<Integer> stack = new Stack<>();
45        stack.push(node);
46        component.add(node);
47
48        visited[node] = true;
49
50        while(!stack.isEmpty()) {
51            int curr = stack.pop();
52
53            if(!map.containsKey(curr)) continue;
54
55            List<Integer> temp = map.get(curr);
56            int len = temp.size();
57
58            for(int i = 0; i < len; i++) {
59                if(!visited[temp.get(i)]) {
60                    stack.push(temp.get(i));
61                    visited[temp.get(i)] = true;
62                    component.add(temp.get(i));
63                }
64            }
65        }
66    }
67}