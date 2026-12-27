class Solution {
    public int totalMoney(int n) {
        int ans = 0;
        int monday = 1;

        while(n > 0) {
            int daily = monday;
            for(int i = 0; i < 7 && n > 0; i++) {
                ans += daily;
                daily++;
                n--;
            }

            monday++;
        }

        return ans;
    }
}