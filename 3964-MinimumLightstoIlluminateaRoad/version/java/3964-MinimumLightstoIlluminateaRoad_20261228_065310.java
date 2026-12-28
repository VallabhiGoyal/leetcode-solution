// Last updated: 12/28/2026, 6:53:10 AM
1class Solution {
2    public int minLights(int[] lights) {
3        int n = lights.length;
4
5        int[] dp = new int[n+1];
6        for(int i = 0; i<n; i++){
7            int v = lights[i];
8
9            if(v == 0) continue;
10            
11            int max = Math.max(0, i - v);
12            int min = Math.min(i+v, n-1);
13
14            dp[max]++;
15            if(min + 1 < n) dp[min+1]--;
16        }
17        
18        boolean[] bulbs = new boolean[n];
19        int currBulbs = 0;
20        for(int i = 0; i<n; i++){
21            currBulbs += dp[i];
22            if(currBulbs > 0) bulbs[i] = true;
23        }
24
25        int ans = 0;
26        for(int i = 1; i<n; i++){
27            if(bulbs[i-1]) continue;
28            
29            ans++;
30            bulbs[i] = true;
31            if(i>0) bulbs[i-1] = true;
32            if(i<n-1) bulbs[i+1] = true;
33        }
34
35        if(!bulbs[n-1]) ans++;
36
37        return ans;
38    }
39}