class Solution {

    private int n;
    private long [] pref;
    private long [] dp;
    private long [] sum;
    public long minimumCost(int[] nums, int[] cost, int k) {
         long M = (long)1e16;
        // n = nums.length;
        // pref = new long [n+1];
        // dp = new long [n+1][n+1];
        // sum = new long [n+1];
        // for (int i = 1; i <= n; ++i){
        //     pref[i] = pref[i-1] + nums[i-1];
        //     sum[i] = sum[i-1] + cost[i-1];
        // }
        // for (int i = 1; i <= n; ++i){
        //     for (int j = 0; j <= n; ++j){
        //         dp[i][j] = M;
        //     }
        // }
       

        // for (int sub = 1; sub <= n; ++sub){
        //     System.out.println("//////////////");
        //     for (int r = 1; r <= n; ++r){
        //         System.out.println(r);

        //         for (int l = 0; l < r ;++l){
                    
        //             long score = pref[r] * sum[r] + k * sub * sum[r] - sum[l] * (k * sub + pref[r]); 
        //             System.out.println(l + " dssf "  + score);

        //             /*

        //             dp_value - sum[l] * k * sub - sum[l] * pref[r]    i need tthe min value of this
        //             // known(dp_value , k , sub , sum[l])


        //             */
            
        //             dp[r][sub] = Math.min(dp[r][sub] , score  + dp[l][sub-1]);
        //         }
        //     }
        // }
       
        // long ans = M;
        // for (int sub = 1; sub <= n; ++sub){
        //     ans = Math.min(ans , dp[n][sub]);
            
        // }
        // return ans;


        n = nums.length;
        pref = new long [n+1];
        sum = new long [n+1];
        dp = new long[n+1];
        for (int i = 1; i <= n; ++i){
            pref[i] = pref[i-1] + nums[i-1];
            sum[i] = sum[i-1] + cost[i-1];
        }

        Arrays.fill(dp , M);
        dp[0] = 0;

        for (int r = 1; r <= n; ++ r){
            for (int l = 0; l < r; ++l){
                long score = dp[l] + pref[r] * (sum[r] - sum[l]) + k * (sum[n] - sum[l]);
                dp[r] = Math.min(score , dp[r]);
            }
        }
        return dp[n];


        
    }
}