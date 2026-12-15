class Solution {
    public int longestGoodSubsequence(int[] nums) {
        return nums.length % 2 == 0 ? nums.length / 2 : (nums.length + 1) / 2 ;
    }
}

// diff of pair of adjascent element  index in subsequence = prime number 
// diff prime number kab aaiga 
// 3 - 1 = 2 , 4 - 1 = 3 , 6 - 1 = 5 means if even - 1 then 

// for odd index diff number will be prime so just number of odd index 