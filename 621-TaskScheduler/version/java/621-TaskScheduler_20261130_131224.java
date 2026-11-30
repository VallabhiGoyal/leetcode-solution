// Last updated: 11/30/2026, 1:12:24 PM
1class Solution {
2    public int leastInterval(char[] tasks, int n) {
3        int[] freq = new int[26];
4
5        int m = tasks.length;
6        if(n == 0) return m;
7
8        for(int i = 0; i<m; i++){
9            int ch = tasks[i] - 'A';
10            freq[ch]++;
11        }
12
13        int maxFreq = 0;
14        int count = 0;
15
16        for(int i = 0; i<26; i++){
17            if(freq[i] > maxFreq){
18                count = 1;
19                maxFreq = freq[i];
20            }else if(maxFreq == freq[i]) count++;
21        } 
22
23        return Math.max(m, (maxFreq - 1) * (n + 1) + count);
24    }
25}