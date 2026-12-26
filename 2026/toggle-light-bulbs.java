class Solution {
    public List<Integer> toggleLightBulbs(List<Integer> bulbs) {
        int [] f = new int[105];
        for (int x : bulbs){
            f[x]++;
        }
        List <Integer > ans = new ArrayList<>();
        for (int i = 1; i <= 100; ++i) if (f[i] % 2 == 1) ans.add(i);
        Collections.sort(ans);
        return ans;
        
    }
}