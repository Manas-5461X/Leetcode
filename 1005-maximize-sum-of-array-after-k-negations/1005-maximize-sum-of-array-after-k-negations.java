class Solution {
    public int largestSumAfterKNegations(int[] nums, int k) {
        PriorityQueue<Integer> pq = new PriorityQueue<>();
     
        for(int x : nums){
            pq.add(x);
        }

        while(k-- > 0){
            int a = pq.poll();
            pq.add(-a);
        }
        
        int sum = 0 ;
        for(int i = 0 ; i < nums.length ; i++ ){
            sum += pq.poll();
        }

        return sum ;
    }
}

// we need maxim possible sum so need to remove minimum number 