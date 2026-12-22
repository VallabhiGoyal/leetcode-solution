// Last updated: 12/22/2026, 5:53:44 AM
1class Solution {
2    public int minDeletion(String s, int k) {
3        int n = s.length();
4
5        int[] freq = new int[26];
6
7        for(int i = 0; i<n; i++) {
8            int ch = s.charAt(i) - 'a';
9            freq[ch]++;
10        }
11
12        Arrays.sort(freq);
13
14        int count = 0;
15
16        for(int i = 0; i + k < 26; i++) {
17            count += freq[i];
18        }
19
20        return count;        
21    }
22}