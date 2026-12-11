// Last updated: 11/12/2026, 09:47:36
1class Solution {
2    public boolean repeatedSubstringPattern(String s) {
3     String str=s+s;
4     String result=str.substring(1,str.length()-1);
5     return result.contains(s);  
6    }
7}