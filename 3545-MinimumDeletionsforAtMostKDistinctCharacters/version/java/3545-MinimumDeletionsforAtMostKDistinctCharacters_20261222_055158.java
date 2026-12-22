// Last updated: 12/22/2026, 5:51:58 AM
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
12        PriorityQueue<Integer> pq = new PriorityQueue<>();
13
14        int count = 0;
15        for(int x : freq) {
16            pq.add(x);
17
18            if(pq.size() > k) {
19                count += pq.poll();
20            }
21        }
22
23        return count;        
24    }
25}