// Last updated: 12/27/2026, 8:14:12 AM
1class Solution {
2    public int maxLevel(int x, int fastRate, int slowRate, int t) {
3        if(x < 70) {
4            int levels = t / fastRate;
5            if(levels + x >= 70) {
6                t -= (70 - x)*fastRate;
7                x = 70;
8            } else {
9                x += levels;
10            }
11        }
12        
13        if(x >= 70) {
14            int levels = t / slowRate;
15            x += levels;
16        }
17
18        return x <= 100 ? x : 100;
19    }
20}