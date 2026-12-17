class Solution {
    public long pickGifts(int[] gifts, int k) {
         PriorityQueue<Integer> pq = new PriorityQueue<>(Collections.reverseOrder());

         for(int x : gifts){
            pq.add(x);
         }
         
         while(k-- > 0){
            int mpile = pq.poll();
            
            pq.add((int) Math.sqrt(mpile));
         }

         long sum = 0;
         for(int x : pq){
             sum = (long) sum + (long)x ; 
         }

         return sum;
    }
}