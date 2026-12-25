class Solution {
    public int flipLights(int n, int presses) {
        n = Math.min(n , 3);
        Set<Integer > states = new HashSet<>();

        n = (1 << n) -1;

        int [] buttons = new int [] {
            0b111,
            0b010,
            0b101,
            0b001
        };

        states.add(0);

        for (int i = 0; i < presses ; ++ i){
            Set<Integer > next = new HashSet<>();

            for (int state : states){
                for (int button : buttons){
                    int wow = state ^ (n & button);
                    next.add(wow);

                }
            }

            states = next;
        }

        return states.size();
    }
}