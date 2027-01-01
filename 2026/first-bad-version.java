/* The isBadVersion API is defined in the parent class VersionControl.
      boolean isBadVersion(int version); */

public class Solution extends VersionControl {
    public int firstBadVersion(int n) {


        int L = 1; int R = n;

        int ans = n;
        while(L <= R){
            int md = L + (R - L ) / 2;
            if (isBadVersion(md)){
                ans = md;
                R = md -1;
            }else {
                L = md + 1;
            }
        }
        return ans;
        
    }
}