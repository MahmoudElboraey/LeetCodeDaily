class Solution {
    public boolean checkString(String s) {
        int lastA = -1;
        int n = s.length();
        int firstB = n;
        
        for (int i = 0; i < n; ++i){
            char c = s.charAt(i);
            if (c == 'b'){
                if (firstB == n) firstB = i;
            }else {
                lastA = i;
            }
        }
        System.out.println("lastA at " + lastA + " and firstB at " + firstB);
        // to return true the lastA must be < firstB 
        return lastA < firstB;
        
    }
}