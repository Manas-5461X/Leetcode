class SmallestInfiniteSet {

    PriorityQueue<Integer> pq = new PriorityQueue<>();
    int curr = 1;

    public SmallestInfiniteSet() {

    }

    public int popSmallest() {
        if (!pq.isEmpty()) {
            return pq.poll();
        }

        return curr++;
    }

    public void addBack(int num) {
        if (num < curr && !pq.contains(num)) {
            pq.add(num);
        }
    }
}

/**
 * Your SmallestInfiniteSet object will be instantiated and called as such:
 * SmallestInfiniteSet obj = new SmallestInfiniteSet();
 * int param_1 = obj.popSmallest();
 * obj.addBack(num);
 */