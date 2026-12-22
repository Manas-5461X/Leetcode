class Solution {
    public boolean isPerfectSquare(int num) {
        long low = 1 ; 
        long high = num ;

        while(low <= high){
          long mid = low + (high - low) / 2;

            if(mid * mid == num) {
                return true;
            }else if (mid * mid < num) {
                low = mid + 1;
            }else {
                high = mid - 1;
            }
        }

        return false;
    }
}

// here binary search would be applicable as 
// check all numbers from start 
/* search for 16 
    1      2       3        4        5        6 
    1      4       9        16       25       36
   too     too    small     got it   big     too
   small   small                             big 
     
 */