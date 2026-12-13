// Last updated: 12/13/2026, 7:43:24 AM
1class Solution {
2    public String replaceDigits(String s) {
3
4        char[] ch = s.toCharArray();
5
6        for (int i = 1; i < ch.length; i += 2) {
7
8            int shift = ch[i] - '0';
9            ch[i] = (char)(ch[i - 1] + shift);
10        }
11
12        return new String(ch);
13    }
14}