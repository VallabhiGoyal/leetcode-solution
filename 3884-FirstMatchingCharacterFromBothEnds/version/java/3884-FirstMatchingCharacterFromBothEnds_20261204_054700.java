// Last updated: 12/4/2026, 5:47:00 AM
1class Solution {
2    public int firstMatchingIndex(String s) {
3        int n = s.length();
4
5        for(int i = 0; i<=n/2; i++){
6            if(s.charAt(i) == s.charAt(n-i-1)) return i;
7        }
8
9        return -1;
10    }
11}