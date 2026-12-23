class Solution {
    public long appealSum(String s) {
        int n = s.length();
        long [] dp = new long[n+1];
        int [] last = new int[26];
        long ans = 0;
        for (int i = 1; i <= n; ++i){
            int c = s.charAt(i-1)-'a';
            dp[i] = dp[i-1] + i - last[c];
            last[c] = i;
            ans+= dp[i];
        }
        return ans;

        
    }
}