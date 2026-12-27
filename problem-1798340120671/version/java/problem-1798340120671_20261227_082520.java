// Last updated: 12/27/2026, 8:25:20 AM
1class Solution {
2    public long findPermutationDifference(String s, String t) {
3        int n = s.length();
4        List<Integer>[] sFreq = new ArrayList[26];
5        List<Integer>[] tFreq = new ArrayList[26];
6
7        for(int i = 0; i< 26; i++) {
8            sFreq[i] = new ArrayList<>();
9            tFreq[i] = new ArrayList<>();
10        }
11
12        for(int i = 0; i < n; i++) {
13            int ch1 = s.charAt(i) - 'a';
14            sFreq[ch1].add(i);
15
16            int ch2 = t.charAt(i) - 'a';
17            tFreq[ch2].add(i);
18        }
19
20        long sum = 0;
21
22        for(int i = 0; i < 26; i++) {
23            if(sFreq[i].isEmpty()) continue;
24
25            for(int j = 0; j < sFreq[i].size(); j++) {
26                sum += Math.abs(sFreq[i].get(j) - tFreq[i].get(j));
27            }
28        }
29
30        return sum;
31    }
32}