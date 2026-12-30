class Solution {
    public String kthDistinct(String[] arr, int k) {

        Map<String , Integer > f = new HashMap<>();
        for (String s : arr){
            f.put(s , f.getOrDefault(s , 0) + 1);
        }

        for (String s : arr){
            if (f.get(s) == 1) --k;
            if (k == 0) return s;
        }
        return "";

        
    }
}