// Last updated: 11/12/2026, 10:16:51
1class Solution {
2    public boolean rotateString(String s, String goal) {
3        if (s.length() != goal.length()) {
4            return false;
5        }
6
7        String str = s + s;
8
9        return str.contains(goal);
10    }
11}