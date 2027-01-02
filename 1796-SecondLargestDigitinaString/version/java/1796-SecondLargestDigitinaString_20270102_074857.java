// Last updated: 1/2/2027, 7:48:57 AM
1class Solution {
2    public int secondHighest(String s) {
3        int max1 = -1;
4        int max2 = -1;
5
6        int n = s.length();
7
8        for(int i = 0; i < n; i++) {
9            int ch = s.charAt(i) - '0';
10
11            if(ch >= 0 && ch <= 9) {
12                if(max1 < ch) {
13                    max2 = max1;
14                    max1 = ch;
15                } else if(max2 < ch && max1 != ch) {
16                    max2 = ch;
17                }
18            }
19        }
20
21        return max2;
22    }
23}