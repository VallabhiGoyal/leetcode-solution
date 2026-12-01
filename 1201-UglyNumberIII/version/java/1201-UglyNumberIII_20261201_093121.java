// Last updated: 12/1/2026, 9:31:21 AM
1class Solution {
2    public int nthUglyNumber(int n, int a, int b, int c) {
3        long ab = lcm(a, b);
4        long bc = lcm(b, c);
5        long ca = lcm(a, c);
6        long abc = lcm(ab, c);
7
8        long low = 0L;
9        long high = 2_000_000_000L;
10
11        while(low <= high){
12            long mid = low + (high - low)/2;
13
14            long count = (mid / a) + (mid / b) + (mid / c)
15                    - (mid / ab) - (mid / bc) - (mid / ca)
16                    + (mid / abc);
17
18            if(count >= n){
19                high = mid - 1;
20            }else{
21                low = mid + 1;
22            }
23        }
24
25        return (int)low;
26    }
27
28    public long gch(long a, long b){
29        while(b != 0){
30            long temp = a % b;
31            a = b;
32            b = temp;
33        }
34
35        return a;
36    }
37
38    public long lcm(long a, long b){
39        return ((long)a*b)/gch(a, b);
40    }
41}