// Last updated: 12/5/2026, 5:52:42 AM
1class Solution {
2    public String resultingString(String s) {
3        StringBuilder sb = new StringBuilder(s);
4
5        int i = 1;
6        while(i>=0 && i < sb.length()){
7            if(i == 0){
8                i++;
9                continue;
10            }
11            int ch1 = sb.charAt(i) - 'a';
12            int ch2 = sb.charAt(i-1) - 'a';
13
14            if(Math.abs(ch1 - ch2) == 1 || (ch1 == 0 && ch2 == 25) || (ch1 == 25 && ch2 == 0)) {
15                sb.deleteCharAt(i);
16                sb.deleteCharAt(i-1);
17                i--;
18            }else{
19                i++;
20            }
21        }
22
23        return sb.toString();
24    }
25}