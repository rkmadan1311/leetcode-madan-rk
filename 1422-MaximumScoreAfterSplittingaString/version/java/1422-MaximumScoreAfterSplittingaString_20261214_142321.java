// Last updated: 14/12/2026, 14:23:21
1class Solution {
2    public int maxScore(String s) {
3
4        int max = 0;
5
6        for (int i = 1; i < s.length(); i++) {
7
8            String left = s.substring(0, i);
9            String right = s.substring(i);
10
11            int zero = 0;
12            int one = 0;
13
14            for (int j = 0; j < left.length(); j++) {
15                if (left.charAt(j) == '0') {
16                    zero++;
17                }
18            }
19
20            for (int j = 0; j < right.length(); j++) {
21                if (right.charAt(j) == '1') {
22                    one++;
23                }
24            }
25
26            max = Math.max(max, zero + one);
27        }
28
29        return max;
30    }
31}