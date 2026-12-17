class Solution {
    public int lastStoneWeight(int[] stones) {
         int cost = 0;
        PriorityQueue<Integer> pq = new PriorityQueue<>(Collections.reverseOrder());

        for(int x : stones){
            pq.add(x);
        }

        while(pq.size() > 1){
            int a = pq.poll();
            int b = pq.poll();

            pq.add(a - b);
            
        }
        return pq.poll() ;
    }
}