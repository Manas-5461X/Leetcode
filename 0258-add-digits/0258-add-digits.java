class Solution {
    public int addDigits(int num) {
        int sum = 0 ;
        int ans = 0 ;
        int ans2 =0 ;
        while(num > 0){
             sum += num % 10 ;
             num = num / 10 ;
        }

        while(sum > 0){
            ans += sum % 10 ;
            sum = sum / 10;
        }

        while(ans > 0){
            ans2 += ans % 10 ;
            ans = ans / 10;
        }

       return ans2 ;
    }
}