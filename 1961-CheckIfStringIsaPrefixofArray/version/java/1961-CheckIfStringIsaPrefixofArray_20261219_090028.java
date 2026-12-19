// Last updated: 12/19/2026, 9:00:28 AM
1class Solution {
2    public boolean isPrefixString(String s, String[] words) {
3        int k = 0;
4        int n = words.length;
5        for(int i = 0; i < n; i++){
6            String s1 = words[i];
7
8            int j = 0;
9
10            while(j < s1.length() && k < s.length()) {
11                if(s1.charAt(j++) != s.charAt(k++)) return false;
12            }
13
14            if(j != s1.length()) return false;
15
16            if(k == s.length()) return i == n - 1 || true;
17        }
18
19        return k == s.length();
20    }
21}