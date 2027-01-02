class Solution {
    public int secondHighest(String s) {
        int max = -1;
        int secondMax = -1;
        for (char c : s.toCharArray()){
            if (Character.isDigit(c)){
                int v = c -'0';
                if (v > max){
                    secondMax = max;
                    max = v;
                }else if (v != max && v > secondMax){
                    secondMax = v;
                }
            }
        }
        return secondMax;
        
    }
}