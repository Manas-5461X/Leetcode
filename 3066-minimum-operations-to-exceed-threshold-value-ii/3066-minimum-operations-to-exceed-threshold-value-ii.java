class Solution {
    public int minOperations(int[] nums, int k) {
        int cost = 0;
        PriorityQueue<Long> pq = new PriorityQueue<>();

        for (int x : nums) {
            pq.add((long) x);
        }

        while (pq.size() > 1 && pq.peek() < k) {
            long a = pq.poll();
            long b = pq.poll();

            pq.add(2 * a + b);
            cost++;
        }

        return cost;
    }
}