// Last updated: 12/15/2026, 6:58:13 AM
1class Solution {
2    public int[][] findFarmland(int[][] land) {
3        int m = land.length;
4        int n = land[0].length;
5
6        List<int[]> ans = new ArrayList<>();
7
8        for (int i = 0; i < m; i++) {
9            for (int j = 0; j < n; j++) {
10
11                if (land[i][j] == 1) {
12                    int r = i;
13                    int c = j;
14
15                    while (r + 1 < m && land[r + 1][j] == 1) {
16                        r++;
17                    }
18
19                    while (c + 1 < n && land[i][c + 1] == 1) {
20                        c++;
21                    }
22
23                    ans.add(new int[]{i, j, r, c});
24
25                    for (int x = i; x <= r; x++) {
26                        for (int y = j; y <= c; y++) {
27                            land[x][y] = 0;
28                        }
29                    }
30                }
31            }
32        }
33
34        return ans.toArray(new int[ans.size()][]);
35    }
36}