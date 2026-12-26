class Solution {
    public int maximumProduct(int[] nums) {
        PriorityQueue<Integer> maxHeap = new PriorityQueue<>(Collections.reverseOrder());

        PriorityQueue<Integer> minHeap = new PriorityQueue<>();

        for(int x : nums) {
            maxHeap.add(x);
            minHeap.add(x);
        }

        int a = maxHeap.poll();
        int b = maxHeap.poll();
        int c = maxHeap.poll();

        int x = minHeap.poll();
        int y = minHeap.poll();

        return Math.max(a * b * c, a * x * y);
    }
}