// Last updated: 11/30/2026, 2:51:30 PM
1class Solution {
2    public int maxTaskAssign(int[] tasks, int[] workers, int pills, int strength) {
3        int n = tasks.length;
4        int m = workers.length;
5
6        Arrays.sort(tasks);
7        Arrays.sort(workers);
8
9        int max = Math.min(n, m);
10
11        return binarySearch(tasks, workers, pills, strength, 0, max);
12    }
13
14    public int binarySearch(int[] tasks, int[] workers, int pills, int strength, int low, int high) {
15        while (low <= high) {
16            int mid = low + (high - low) / 2;
17
18            boolean temp = check(tasks, workers, pills, strength, mid);
19
20            if (temp) {
21                low = mid + 1;
22            } else {
23                high = mid - 1;
24            }
25        }
26
27        return low-1;
28    }
29
30    public boolean check(int[] tasks, int[] workers, int pills, int strength, int k) {
31        int m = workers.length;
32        Deque<Integer> deque = new ArrayDeque<>();
33
34        int i = 0;
35        int j = m - k;
36
37        for (; j < m; j++) {
38            int worker = workers[j];
39
40            while (i < k && tasks[i] <= worker + strength) {
41                deque.addLast(tasks[i]);
42                i++;
43            }
44
45            if (deque.isEmpty())
46                return false;
47
48            if (deque.peekFirst() <= worker) {
49                deque.pollFirst();
50            } else {
51                if (pills == 0)
52                    return false;
53                pills--;
54                deque.pollLast();
55            }
56        }
57
58        return true;
59    }
60}