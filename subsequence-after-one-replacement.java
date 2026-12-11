class Solution {
    private Map<Character , ArrayList<Integer > > g;
    private int subLength;
    private int sLength;
    private int [][] dp;
    private int M ;

    private int getIndex(int value , ArrayList<Integer > g){
        int ans = M;
        if (g == null) return ans;
        int L = 0;
        int R = g.size() - 1;
       
        while (L <= R){
            int md = L + (R - L) / 2;
            int idx = g.get(md);
            if (idx > value){
                ans = idx;
                R = md -1;
            }else {
                L = md + 1;
            }
        }
        return ans;
    } 

    public boolean canMakeSubsequence(String s, String t) {
        subLength = s.length();
        sLength = t.length();
        g = new HashMap<>();
        dp = new int[subLength+1][2];
        M = subLength + sLength + 2;

        for (int i = 0; i <= subLength; ++i){
            for (int j = 0;j < 2; ++j){
                dp[i][j] = M;
            }
        }

        for (int i = 0; i < sLength; ++i){
            g.computeIfAbsent(t.charAt(i) , k -> new ArrayList<>()).add(i);
        }


        dp[0][1] = 0;
        dp[0][0] = getIndex(-1 , g.get(s.charAt(0)));

 
        for (int i = 1; i < subLength; ++i){
            char c = s.charAt(i);
            for (int used = 0; used < 2 ; ++used){
                
                if (used == 0){
                    // take from dp[i-1][0]
                    int value = dp[i-1][0];
                    dp[i][0] = getIndex(value , g.get(c));

                }else {
                    // take it from dp[i-1][0] or , 
                    dp[i][1] = Math.min(getIndex(dp[i-1][1] , g.get(c)) , dp[i-1][0] + 1);
                }
            }
        }



        return Math.min(dp[subLength-1][0] , dp[subLength-1][1]) < sLength;

        
    }
}
