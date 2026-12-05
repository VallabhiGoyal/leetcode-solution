// Last updated: 12/5/2026, 5:59:40 AM
1class Solution {
2    public String resultingString(String s) {
3        StringBuilder sb=new StringBuilder();
4        for(char ch:s.toCharArray()){
5            if(sb.length()>=1){
6                int diff=Math.abs(ch-sb.charAt(sb.length()-1));
7                if(diff==1 || diff==25){
8                    sb.deleteCharAt(sb.length()-1);
9                    continue;
10                }
11            }
12            sb.append(ch);
13        }
14        return sb.toString();
15    }
16}