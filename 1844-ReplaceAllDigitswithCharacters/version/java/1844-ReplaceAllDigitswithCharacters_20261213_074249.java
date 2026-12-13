// Last updated: 12/13/2026, 7:42:49 AM
1class Solution {
2    public String replaceDigits(String s) {
3        int n = s.length();
4        StringBuilder sb = new StringBuilder(s);
5
6        for(int i = 1; i<n; i += 2) {
7            char ch = (char)(s.charAt(i-1) + (s.charAt(i) - '0'));
8
9            sb.setCharAt(i, ch);
10        }
11
12        return sb.toString();
13    }
14}