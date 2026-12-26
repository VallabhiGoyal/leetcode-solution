// Last updated: 12/26/2026, 9:03:26 AM
1class Solution {
2    public List<Integer> toggleLightBulbs(List<Integer> bulbs) {
3        List<Integer> list = new ArrayList<>();
4
5        int[] count = new int[101];
6        for(int i = 0; i<bulbs.size(); i++){
7            count[bulbs.get(i)]++;
8        }
9
10        for(int i = 1; i<101; i++){
11            if(count[i]%2!=0){
12                list.add(i);
13            }
14        }
15
16        return list;
17    }
18}