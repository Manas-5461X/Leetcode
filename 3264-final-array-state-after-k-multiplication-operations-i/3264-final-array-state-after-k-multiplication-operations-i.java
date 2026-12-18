class Solution {
    public int[] getFinalState(int[] nums, int k, int multiplier) {
        PriorityQueue<Integer> pq = new PriorityQueue<>();

        for(int x : nums) {
            pq.add(x);
        }

        while(k-- > 0) {
            int a = pq.poll();
            for(int i = 0; i < nums.length; i++) {
                if (nums[i] == a) {
                    nums[i] = a * multiplier;
                    break;
                }
            }
            pq.add(a * multiplier);
        }
        return nums;
    }
}