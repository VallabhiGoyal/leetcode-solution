// Last updated: 1/1/2027, 7:11:36 AM
1/* The isBadVersion API is defined in the parent class VersionControl.
2      boolean isBadVersion(int version); */
3
4public class Solution extends VersionControl {
5    public int firstBadVersion(int n) {
6        int start = 1;
7        int end = n;
8        while (start < end) {
9            int mid = start + (end - start) / 2;
10            if (isBadVersion(mid) == true) {
11                end = mid;
12            } else {
13                start = mid + 1;
14            }
15        }
16        return start;
17    }
18
19}