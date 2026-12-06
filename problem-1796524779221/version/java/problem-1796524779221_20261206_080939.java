// Last updated: 12/6/2026, 8:09:39 AM
1class Solution {
2    public int[] simulateArray(int[] nums, int k) {
3        int n = nums.length;
4
5        int[] updated = Arrays.copyOf(nums, nums.length);
6
7        for (int count = 0; count < k; count++) {
8            for (int i = 0; i < n; i++) {
9                if (i > 0 && nums[i] > nums[i - 1]) {
10                    updated[i]++;
11                }
12                if (i < n - 1 && nums[i] <= nums[i + 1]) {
13                    updated[i]--;
14                }
15            }
16
17            nums = Arrays.copyOf(updated, updated.length);
18        }
19
20        return updated;
21    }
22}