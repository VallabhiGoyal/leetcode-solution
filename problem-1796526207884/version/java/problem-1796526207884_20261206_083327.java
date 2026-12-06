// Last updated: 12/6/2026, 8:33:27 AM
1class Solution {
2    public int minOperations(int[] nums) {
3        int n = nums.length;
4
5        Map<Integer, Integer> parent = new HashMap<>();
6        
7        for(int i = 0; i<n; i++){
8            parent.put(nums[i], nums[i]);
9        }
10
11        int i = 0; 
12        int j = n-1;
13
14        while(i < j) {
15            if(nums[i] != nums[j]) {
16                helper(nums[i], nums[j], parent);
17            }
18            i++;
19            j--;
20        }
21
22        Map<Integer, Integer> countDistinct = new HashMap<>();
23        for(int key : parent.keySet()) {
24            int node = find(key, parent);
25            countDistinct.merge(node, 1, Integer::sum);
26        }
27
28        int ans = 0;
29        for(int value : countDistinct.values()){
30            ans += value-1;
31        }
32
33        return ans;
34    }
35
36    public void helper(int a, int b, Map<Integer, Integer> parent) {
37        int tempA = find(a, parent);
38        int tempB = find(b, parent);
39
40        if(tempA != tempB) parent.put(tempA, tempB);
41    }
42
43    public int find(int x, Map<Integer, Integer> parent) {
44        if(parent.get(x) != x) {
45            parent.put(x, find(parent.get(x), parent));
46        }
47
48        return parent.get(x);
49    }
50}