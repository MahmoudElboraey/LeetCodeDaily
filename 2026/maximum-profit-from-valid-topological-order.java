class Solution {

    private ArrayList<Integer > g [];
    private int [] dp;

    private boolean mnwr(int mask , int bit){
        return (mask & (1 << bit)) > 0;
    }

    private boolean contains(int mask , int inner){
        return (mask & inner) == inner;
    }


    public int maxProfit(int n, int[][] edges, int[] score) {
        g = new ArrayList[n];
        for (int i = 0; i < n; ++i) g[i] = new ArrayList<>();

        int [] inDeg = new int[n];
        for (int [] e : edges){
            int u = e[0];
            int v = e[1];
            inDeg[v]++;
            g[u].add(v);
        }
        int mask = (1 << n) ;
        dp = new int[mask];


        ArrayDeque<Integer > q = new ArrayDeque<>();

        // sort based on score 

        int [] par = new int[n];

        for (int i = 0; i < n; ++i){
            if (inDeg[i] == 0){
                q.add(i);
                dp[(1 << i)] = score[i];
                
            }
        }


        int ans = 0;
        while (!q.isEmpty()){
            int node = q.poll();

            for (int ch : g[node]){
                --inDeg[ch];
                par[ch]|= (par[node] | (1 << node));
                if (inDeg[ch] == 0){
                    q.add(ch);
                }
            }

        }

        for (int newMask = 0; newMask < mask ; ++newMask){ // how to check that it's legal for this mask 
            int ones = Integer.bitCount(newMask) + 1;
            if (dp[newMask] == 0) continue;

            for (int bit = 0; bit < n; ++bit){ // this the current new node 
                if ( mnwr(newMask , bit) || !contains(newMask , par[bit])) continue;
                int curMask = (newMask | (1 << bit));
                dp[curMask] = Math.max(dp[curMask] , ones * score[bit] + dp[newMask]);
            

            }
        }

        return dp[mask -1];
    }
}