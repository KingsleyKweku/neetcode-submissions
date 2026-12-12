class MedianFinder {
    private PriorityQueue<Integer> small; // max-heap (lower half)
    private PriorityQueue<Integer> large; // min-heap (upper half)

    public MedianFinder() {
        small = new PriorityQueue<>(Collections.reverseOrder());
        large = new PriorityQueue<>();
    }

    public void addNum(int num) {
        small.offer(num);                 // 1. push into lower half
        large.offer(small.poll());        // 2. move lower half's biggest up
        if (large.size() > small.size()) {
            small.offer(large.poll());    // 3. rebalance: small keeps the extra
        }
    }

    public double findMedian() {
        if (small.size() > large.size()) return small.peek();
        return (small.peek() + large.peek()) / 2.0;
    }
}