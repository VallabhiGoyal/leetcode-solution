// Last updated: 12/11/2026, 6:58:49 AM
1class Solution {
2    public int[] arrayChange(int[] nums, int[][] operations) {
3        int n = nums.length;
4
5        Map<Integer, Integer> map = new HashMap<>();
6        for(int i = 0; i<n; i++){
7            map.put(nums[i], i);
8        }
9
10        int m = operations.length;
11        for(int i = 0; i<m; i++){
12            int a =  operations[i][0];
13            int b = operations[i][1];
14
15            int temp1 = map.get(a);
16
17            map.put(b, temp1);
18            nums[temp1] = b;
19        }
20
21        return nums;
22    }
23}