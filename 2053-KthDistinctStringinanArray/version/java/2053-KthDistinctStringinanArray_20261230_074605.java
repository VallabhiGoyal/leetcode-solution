// Last updated: 12/30/2026, 7:46:05 AM
1class Solution {
2    public String kthDistinct(String[] arr, int k) {
3        int n = arr.length;
4
5        Map<String, Integer> map = new HashMap<>();
6        for(int i = 0; i < n; i++) {
7            map.merge(arr[i], 1, Integer::sum);
8        }
9
10        int count = 0;
11        for(int i = 0; i < n; i++) {
12            if(map.get(arr[i]) == 1) count++;
13            if(count == k) return arr[i];
14        }
15
16        return "";
17    }
18}