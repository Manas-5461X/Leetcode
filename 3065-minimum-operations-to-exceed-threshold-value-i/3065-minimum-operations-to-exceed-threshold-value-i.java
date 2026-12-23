class Solution {
    public int minOperations(int[] nums, int k) {
        PriorityQueue<Integer> pq = new PriorityQueue<>();

        for(int x : nums){
            pq.add(x);
        }
        int count = 0 ;

        while(pq.peek() < k){
            int a = pq.poll();

            count++;
        }
        return count ;
    }
}