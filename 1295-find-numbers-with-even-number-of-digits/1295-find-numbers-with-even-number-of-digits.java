class Solution {
    public int findNumbers(int[] nums) {
        int evenDigit = 0;

        for(int i = 0; i < nums.length; i++) {
            int count = (int) Math.log10(nums[i]) + 1;

            if(count % 2 == 0) {
                evenDigit++;
            }
        }

        return evenDigit;
    }
}

// for any positve integer n , integer value of (log10(n) + 1) will give number of digits thats cool 