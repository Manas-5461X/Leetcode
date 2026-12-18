class Solution {
    public int maximumProduct(int[] nums, int k) {
        int mod = 1000000007;
        PriorityQueue<Integer> pq = new PriorityQueue<>();

        for (int x : nums) {
            pq.add(x);
        }

        while (k-- > 0) {
            int a = pq.poll();
            pq.add(a + 1);
        }

        long prod = 1;

        for (int i = 0; i < nums.length; i++) {
            prod = (prod * pq.poll()) % mod;
        }

        return (int) prod;
    }
}