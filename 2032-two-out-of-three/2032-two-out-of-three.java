class Solution {
    public List<Integer> twoOutOfThree(int[] nums1, int[] nums2, int[] nums3) {
        HashSet<Integer> seen = new HashSet<>();
        HashSet<Integer> ans = new HashSet<>();

        for(int x : nums1)
            seen.add(x);

        for(int x : nums2) {
            if(seen.contains(x))
                ans.add(x);
        }

        for(int x : nums2)
            seen.add(x);

        for(int x : nums3) {
            if(seen.contains(x))
                ans.add(x);
        }

        return new ArrayList<>(ans);
    }
}