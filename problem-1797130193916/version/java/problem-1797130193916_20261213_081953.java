// Last updated: 12/13/2026, 8:19:53 AM
1class Solution {
2    public long countPairs(int[] nums, int d) {
3        int n = nums.length;
4
5        int[] sum = new int[100];
6
7        long ans = 0;
8        for(int i = 0; i<n; i++) {
9            int idx = i - d;
10            if(idx >= 0) {
11                sum[sumDigits(nums[idx])]++;
12            }
13
14            ans += sum[sumDigits(nums[i])];
15        }
16        
17        return ans;
18    }
19
20    public int sumDigits(int n) {
21        int sum = 0;
22
23        while(n > 0) {
24            int remain = n % 10;
25            sum += remain;
26            n /= 10;
27        }
28
29        return sum;
30    }
31}