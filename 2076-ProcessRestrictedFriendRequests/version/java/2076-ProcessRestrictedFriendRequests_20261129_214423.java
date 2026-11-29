// Last updated: 11/29/2026, 9:44:23 PM
1class Solution {
2    public boolean[] friendRequests(int n, int[][] restrictions, int[][] requests) {
3        boolean[] ans = new boolean[requests.length];
4
5        int[] par = new int[n];
6        for(int i = 0; i<n; i++){
7            par[i] = i;
8        }
9
10        for(int i = 0; i<requests.length; i++){
11            int u = find(par, requests[i][0]);
12            int v = find(par, requests[i][1]);
13
14            if(u == v){
15                ans[i] = true;
16                continue;
17            }
18
19            boolean valid = true;
20
21            for(int[] r : restrictions){
22                int a = find(par, r[0]);
23                int b = find(par, r[1]);
24
25                if((a == u && b == v) || (a == v && b == u)){
26                    valid = false;
27                    break;
28                }
29            }
30
31            if(valid){
32                par[u] = v;
33                ans[i] = true;
34            }
35        }
36
37        return ans;
38    }
39
40    private int find(int[] par, int x){
41        if(par[x] == x) return x;
42        return par[x] = find(par, par[x]);
43    }
44}