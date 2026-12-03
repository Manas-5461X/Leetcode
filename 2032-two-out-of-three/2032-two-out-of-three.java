class Solution {
    public List<Integer> twoOutOfThree(int[] nums1, int[] nums2, int[] nums3) {

        TreeSet<Integer> seen = new TreeSet<>();
        TreeSet<Integer> ans = new TreeSet<>();

        for (int x : nums1)
            seen.add(x);

        //common elements between nums1 and nums2
        for (int x : nums2) {
            if (seen.contains(x))
                ans.add(x);
        }

        // store elements of nums2 
        for (int x : nums2)
            seen.add(x);

        //common elements of nums3 with nums1 or nums2
        for (int x : nums3) {
            if (seen.contains(x))
                ans.add(x);
        }

        return new ArrayList<>(ans);
    }
}