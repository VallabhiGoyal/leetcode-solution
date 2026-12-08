// Last updated: 12/8/2026, 2:15:52 PM
1class Solution {
2    public int minimumAverageDifference(int[] nums) {
3        int n = nums.length;
4        
5        long[] prefix = new long[n];
6        prefix[0] = nums[0];
7        for(int i = 1; i<n; i++){
8            prefix[i] = prefix[i-1] + nums[i];
9        }
10
11        long[] suffix = new long[n];
12        suffix[n-1] = nums[n-1];
13        for(int i = n-2; i>=0; i--) {
14            suffix[i] = suffix[i+1] + nums[i];
15        }
16
17        long min = Long.MAX_VALUE;
18        int minIdx = 0;
19
20        for(int i = 0; i<n; i++) {
21            long temp1 = prefix[i]/(i+1);
22            long temp2 = 0;
23            if(i != n-1) {
24                temp2 = (suffix[i]-nums[i])/(n-i-1);
25            }
26            long curr = Math.abs(temp1 - temp2);
27            if(curr < min) {
28                min = curr;
29                minIdx = i;
30            }
31        }
32
33        return minIdx;
34    }
35}