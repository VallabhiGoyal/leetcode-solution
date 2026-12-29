// Last updated: 12/29/2026, 8:35:30 AM
1class Solution {
2    public int maxProfit(int n, int[][] edges, int[] score) {
3        int m = 1 << n;
4        int[] pre = new int[n];
5
6        for (int[] edge : edges) {
7            pre[edge[1]] |= (1 << edge[0]);
8        }
9
10        long[] dp = new long[m];
11        Arrays.fill(dp, Long.MIN_VALUE);
12        dp[0] = 0;
13
14        for (int mask = 0; mask < m; mask++) {
15            if (dp[mask] == Long.MIN_VALUE) continue;
16
17            int pos = Integer.bitCount(mask) + 1;
18
19            for (int i = 0; i < n; i++) {
20                if ((mask & (1 << i)) == 0 &&
21                    (pre[i] & mask) == pre[i]) {
22
23                    int newMask = mask | (1 << i);
24
25                    dp[newMask] = Math.max(
26                        dp[newMask],
27                        dp[mask] + (long) score[i] * pos
28                    );
29                }
30            }
31        }
32
33        return (int) dp[m - 1];
34    }
35}