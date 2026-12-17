
  class Solution {
      public int longestArithmetic(int[] a) {
          int n = a.length;

          int[] pre = new int[n];   
          pre[0] = 1;
          pre[1] = 2;
          for (int i = 2; i < n; i++) {
              pre[i] = (a[i] - a[i-1] == a[i-1] - a[i-2]) ? pre[i-1] + 1 : 2;
          }

          int[] suf = new int[n];   
          suf[n-1] = 1;
          suf[n-2] = 2;
          for (int i = n - 3; i >= 0; i--) {
              suf[i] = (a[i+1] - a[i] == a[i+2] - a[i+1]) ? suf[i+1] + 1 : 2;
          }

          int ans = 2;
          for (int i = 0; i < n; i++) {
              
              int left  = (i == 0)     ? 0 : pre[i-1];
              int right = (i == n - 1) ? 0 : suf[i+1];
              ans = Math.max(ans, Math.max(left, right) + 1);

             
              if (i > 0 && i < n - 1) {
                  int gap = a[i+1] - a[i-1];
                  if (gap % 2 == 0) {
                      int d = gap / 2;
                      int l = (i >= 2     && a[i-1] - a[i-2] == d) ? pre[i-1] : 1;
                      int r = (i <= n - 3 && a[i+2] - a[i+1] == d) ? suf[i+1] : 1;
                      ans = Math.max(ans, l + 1 + r);
                  }
              }
          }
          return ans;
      }
  }