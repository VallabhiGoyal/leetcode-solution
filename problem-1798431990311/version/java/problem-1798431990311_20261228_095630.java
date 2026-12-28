// Last updated: 12/28/2026, 9:56:30 AM
1class Solution {
2    public int[] smallestSufficientTeam(String[] req_skills, List<List<String>> people) {
3        int n = req_skills.length;
4        int m = people.size();
5
6        Map<String, Integer> map = new HashMap<>();
7
8        for (int i = 0; i < n; i++) {
9            map.put(req_skills[i], 1 << i);
10        }
11
12        int[] skills = new int[m];
13
14        for (int i = 0; i < m; i++) {
15            int num = 0;
16
17            for (String skill : people.get(i)) {
18                num |= map.get(skill);
19            }
20            skills[i] = num;
21        }
22
23        int totalMasks = 1 << n;
24
25        List<Integer>[] dp = new ArrayList[totalMasks];
26        dp[0] = new ArrayList<>();
27
28        for (int i = 0; i < m; i++) {
29            List<Integer>[] previous = dp.clone();
30
31            for (int mask = 0; mask < totalMasks; mask++) {
32                if (previous[mask] == null) continue;
33
34                int newMask = mask | skills[i];
35
36                if (newMask == mask) continue;
37
38                if (dp[newMask] == null || dp[newMask].size() > previous[mask].size() + 1) {
39
40                    dp[newMask] = new ArrayList<>(previous[mask]);
41                    dp[newMask].add(i);
42                }
43            }
44        }
45
46        List<Integer> result = dp[totalMasks - 1];
47
48        return result.stream().mapToInt(Integer::intValue).toArray();
49    }
50}