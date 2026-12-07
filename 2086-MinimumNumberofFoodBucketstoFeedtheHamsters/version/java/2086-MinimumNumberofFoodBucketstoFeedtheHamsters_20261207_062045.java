// Last updated: 12/7/2026, 6:20:45 AM
1class Solution {
2    public int minimumBuckets(String hamsters) {
3        int n = hamsters.length();
4        char[] arr = hamsters.toCharArray();
5
6        int count = 0;
7
8        for (int i = 0; i < n; i++) {
9            if (arr[i] == 'H') {
10                
11                if (i > 0 && arr[i - 1] == 'B') {
12                    continue;
13                }
14
15                if (i + 1 < n && arr[i + 1] == '.') {
16                    arr[i + 1] = 'B';
17                    count++;
18                } 
19                else if (i > 0 && arr[i - 1] == '.') {
20                    arr[i - 1] = 'B';
21                    count++;
22                } 
23                else {
24                    return -1;
25                }
26            }
27        }
28
29        return count;
30    }
31}