// Last updated: 12/23/2026, 6:32:44 AM
1class Solution {
2    public char[][] updateBoard(char[][] board, int[] click) {
3        int row = click[0];
4        int col = click[1];
5
6        if (board[row][col] == 'M') {
7            board[row][col] = 'X';
8            return board;
9        }
10
11        return update(board, click[0], click[1]);
12    }
13
14    public char[][] update(char[][] board, int row, int col) {
15        int m = board.length;
16        int n = board[0].length;
17
18        int[][] dirs = { { -1, 0 }, { -1, 1 }, { 0, 1 }, { 1, 1 }, { 1, 0 }, { 1, -1 }, { 0, -1 }, { -1, -1 } };
19
20        if (board[row][col] == 'E') {
21            int mines = 0;
22
23            for (int i = 0; i < 8; i++) {
24                int nr = row + dirs[i][0];
25                int nc = col + dirs[i][1];
26
27                if (nr < 0 || nr >= m || nc < 0 || nc >= n)
28                    continue;
29
30                if (board[nr][nc] == 'M') {
31                    mines++;
32                }
33            }
34
35            if (mines != 0) {
36                board[row][col] = (char)(mines + '0');
37            } else {
38                board[row][col] = 'B';
39
40                for (int i = 0; i < 8; i++) {
41                    int nr = row + dirs[i][0];
42                    int nc = col + dirs[i][1];
43
44                    if (nr < 0 || nr >= m || nc < 0 || nc >= n)
45                        continue;
46
47                    update(board, nr, nc);
48                }
49            }
50
51        }
52
53        return board;
54    }
55}