class Solution {
    public int[] rearrangeArray(int[] nums, long k) {
        int n = nums.length;
        Arrays.sort(nums);

        long prefix = 0;

        for(int i = 0; i < n; i++){
            prefix += nums[i];
            if(prefix == k){

                if(i == n - 1 || nums[0] == nums[n - 1]){
                    return new int[]{};
                }

                // if swapping last element is same as what we want to swap then swap other 
                int j = i;

                if (nums[i] == nums[n - 1]) {
                    j = 0;
                }

                // swap
                int temp = nums[j];
                nums[j] = nums[n - 1];
                nums[n - 1] = temp;

                return nums;
            }
        }

        return nums;
    }
}