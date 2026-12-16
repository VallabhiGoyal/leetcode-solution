// Last updated: 12/16/2026, 6:34:22 AM
1class Solution {
2    public String destCity(List<List<String>> paths) {
3        int n = paths.size();
4
5        Map<String, String> map = new HashMap<>();
6
7        for(int i = 0; i < n; i++) {
8            List<String> path = paths.get(i);
9            String u = path.get(0);
10            String v = path.get(1);
11
12            map.put(u, v);
13        }
14
15        for(int i = 0; i < n; i++) {
16            List<String> path = paths.get(i);
17            String v = path.get(1);
18
19            if(!map.containsKey(v)) return v;
20        }
21
22        return "";
23    }
24}