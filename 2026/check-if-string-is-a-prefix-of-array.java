class Solution {
    public boolean isPrefixString(String s, String[] words) {
        int sz = s.length();
        int j = 0;
        for (String word : words){
            int k = 0;
            int n = word.length();
            while(j < sz && k < n && word.charAt(k) == s.charAt(j)){
                ++j;
                ++k;
            }
            if (k != n) return false;
            if (j == sz) return true;
            
        }
        return false;
        
    }
}