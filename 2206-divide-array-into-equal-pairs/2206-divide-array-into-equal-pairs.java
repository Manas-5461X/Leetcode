class Solution {
/*  Whenever an element appears:
     - If it doesn't exist in the set, add it.
     - If it already exists in the set, remove it because we have found a pair.
     - If everything gets paired, the set will become empty. 
*/
    public boolean divideArray(int[] nums) {
        TreeSet<Integer> set = new TreeSet<>();

        for(int x : nums) {
            if(set.contains(x))
                set.remove(x);
            else
                set.add(x);
        }

        return set.isEmpty();
    }
}