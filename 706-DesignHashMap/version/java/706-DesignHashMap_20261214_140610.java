// Last updated: 14/12/2026, 14:06:10
1class MyHashMap {
2
3    int[] arr;
4
5    public MyHashMap() {
6        arr = new int[1000001];
7        java.util.Arrays.fill(arr, -1);
8    }
9
10    public void put(int key, int value) {
11        arr[key] = value;
12    }
13
14    public int get(int key) {
15        return arr[key];
16    }
17
18    public void remove(int key) {
19        arr[key] = -1;
20    }
21}