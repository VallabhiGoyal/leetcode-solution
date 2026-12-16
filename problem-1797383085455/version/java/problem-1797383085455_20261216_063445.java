// Last updated: 12/16/2026, 6:34:45 AM
1class Solution {
2    public String destCity(List<List<String>> A) {
3        int n = A.size();
4        HashSet<String> sources = new HashSet<>();
5        
6        for(int i = 0 ; i < n ; i++){
7            sources.add(A.get(i).get(0));
8        }
9
10        for(int i = 0 ; i < n ; i++){
11            if(!sources.contains(A.get(i).get(1))){
12                return A.get(i).get(1);
13            }
14        }
15
16        return "";
17    }
18}