class Solution {
    public int findCenter(int[][] edges) {
        int n = edges.length;
        int [] degree = new int [n + 1];
        for (int [] e : edges){
            for (int u : e){
                degree[--u]++;
            }
        }
        int ans = n;
        for (int i = 0; i <= n; ++i){
            if (degree[i] == n){
                return i + 1;
            }
        }

        return ans;
        
    }
}