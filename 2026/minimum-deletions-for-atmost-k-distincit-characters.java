class Solution {
    public int minDeletion(String s, int k) {
        int [] freq = new int[26];
        int count = 0;
        for (char c : s.toCharArray()){
            count += (freq[c-'a']++ == 0 ? 1 : 0);
        }
        int [] f = new int[count];
        int j = 0;
        for (int i = 0; i < 26; ++i){
            if (freq[i] != 0) f[j++] = freq[i];
        }
        Arrays.sort(f);
        int ans = 0;
        for (int m = count -1; k > 0 && m >= 0; --m , --k){
            ans+= f[m];
        }
        return s.length() -ans;
        
    
        
        
    }
}