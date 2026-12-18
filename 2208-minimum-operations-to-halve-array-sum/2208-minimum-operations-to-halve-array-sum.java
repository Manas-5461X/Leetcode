class Solution {
    public int halveArray(int[] nums) {
        PriorityQueue<Double> pq = new PriorityQueue<>(Collections.reverseOrder());

        int count = 0;
        double sum = 0;

        for(int x : nums) {
            pq.add((double) x);
            sum += x;
        }

        double target = sum / 2.0;

        while(sum > target) {
            double a = pq.poll();
            pq.add(a / 2.0);
            sum -= a / 2.0;
            count++;
        }
        return count;
    }
}