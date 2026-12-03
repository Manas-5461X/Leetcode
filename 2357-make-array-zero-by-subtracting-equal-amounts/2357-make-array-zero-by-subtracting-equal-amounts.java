class Solution {
    // Equal values become zero together. Different values become zero separately so for each step one of value will definetely become 0 and in TreeSet there are no duplicate values and 0 .
    public int minimumOperations(int[] nums) {
        TreeSet<Integer> set = new TreeSet<>() ;

        for(int x : nums){
            if(x != 0){
                set.add(x) ;
            }
        }
        return set.size() ;
    }
}