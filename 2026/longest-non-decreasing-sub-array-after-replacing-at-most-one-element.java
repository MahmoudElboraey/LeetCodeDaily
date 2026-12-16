class Solution {
    public int longestSubarray(int[] a) {
        /*
           x y z 
           - if we can to replace y
           - we should get the maximum length of prefix such that a[i] >= a[i-1]
           - we should get the maximum length such that a[i] <= a[i+1]
        */

        int n = a.length;
        int [] prefix = new int [n];
        for (int i = 1; i < n; ++i){
            if (a[i] >= a[i-1]) prefix[i] = 1 + prefix[i-1];
            
        }
        

        int [] suffix = new int[n];
        int ans = 1;
        for (int i = n-2; i >= 0; --i){
            if (a[i] <= a[i+1])
                suffix[i] = 1 + suffix[i+1];
            
            
        }


        if (n > 1){
            ans = Math.max(ans , 2 + suffix[1]);
            ans = Math.max(ans , 2 + prefix[n-2]);
        }
        for (int i = 1; i + 1 < n; ++i){
            // i-1 , i , i+ 1
            // replace i 
            if (a[i+1] >= a[i-1]){
                ans = Math.max(ans , 1 + 2 + prefix[i-1] + suffix[i+1]);
            }
            ans = Math.max(ans , 2 + prefix[i]);
            ans = Math.max(ans , 2 + suffix[i]);

            // change current + 1 

        }
        return ans;

    }
}