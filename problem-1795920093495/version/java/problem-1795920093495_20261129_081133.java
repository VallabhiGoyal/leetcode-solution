// Last updated: 11/29/2026, 8:11:33 AM
1class Solution {
2    public int countValidStrings(int n, int k) {
3        int[] arr = new int[n];
4        long MOD = 1000000007;
5        
6        for(int i = 0; i<n; i++){
7            if(i - k < 0){
8                arr[i] = 26;
9            }else{
10                arr[i] = 25;
11            }
12        }
13
14        long ans = 1;
15        for(int i = 0; i<n; i++){
16            ans = (ans % MOD * arr[i]) % MOD;
17        }
18
19        return (int)ans;
20    }
21}