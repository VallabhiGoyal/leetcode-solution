// Last updated: 12/22/2026, 8:13:51 AM
1class Solution {
2    public int countBattleships(char[][] board) {
3        int m = board.length;
4        int n = board[0].length;
5
6        int count = 0;
7        for(int i = 0; i < m; i++) {
8            for(int j = 0; j < n; j++) {
9                if(board[i][j] == '.') continue;
10
11                Stack<int[]> stack = new Stack<>();
12                stack.push(new int[]{i, j});
13                board[i][j] = '.';
14
15                while(!stack.isEmpty()) {
16                    int[] curr = stack.pop();
17                    int tempi = curr[0];
18                    int tempj = curr[1];
19
20                    if(tempi + 1 < m && board[tempi+1][tempj] == 'X'){
21                        board[tempi+1][tempj] = '.';
22                        stack.push(new int[]{tempi+1, tempj});
23                    } else if(tempj + 1 < n && board[tempi][tempj+1] == 'X') {
24                        board[tempi][tempj+1] = '.';
25                        stack.push(new int[]{tempi, tempj+1});
26                    }
27                } 
28
29                count++;
30            }
31        }
32
33        return count;
34    }
35}