class Solution {
    public int sumOfTheDigitsOfHarshadNumber(int x) {
        int digitSum = 0 ;
        int temp = x ;
        while( temp > 0){
            int digit = temp % 10 ;
            digitSum += digit ;
            temp /= 10 ;
        }
        if(x % digitSum == 0){
            return digitSum ;
        }

        return -1 ;
    }
}