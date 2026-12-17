class Solution {
    public int minStoneSum(int[] piles, int k) {
        PriorityQueue<Integer> pq = new PriorityQueue<>(Collections.reverseOrder());

        for(int x : piles) {
            pq.add(x);
        }

        while(k-- > 0) {
            int a = pq.poll();
            pq.add(a - a / 2);
        }

        int sum = 0;
        for(int x : pq) {
            sum += x;
        }

        return sum;
    }
}

//We want the minimum number of stones remaining, which means we need to remove the maximum number of stones possible in every operation