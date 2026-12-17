class Solution {
    public long maxKelements(int[] nums, int k) {
        PriorityQueue<Integer> pq = new PriorityQueue<>(Collections.reverseOrder());
        long score = 0 ;
        for(int x : nums){
            pq.add(x);
        }

        while(k-- > 0){
            int a = pq.poll();
            score += (long) a;
            pq.add((int)Math.ceil(a/3.0));
        }

        System.out.println(pq);

        return score ;
    }
}