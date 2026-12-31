class Solution {
    public int differenceOfSum(int[] nums) {
        int elementSum = 0 ;
        for(int x : nums){
                elementSum += x ;
        }

        int digitSum = 0 ;
        for(int i = 0 ; i < nums.length ; i++){
            while(nums[i] > 0){
                 int digit = nums[i] % 10 ;
                 digitSum += digit ;
                 nums[i] /= 10 ;
            }
        }
        return Math.abs(digitSum - elementSum) ;
    }
}