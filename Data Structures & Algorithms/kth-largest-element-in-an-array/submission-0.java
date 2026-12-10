class Solution {
    public int findKthLargest(int[] nums, int k) {
        PriorityQueue<Integer> heap = new PriorityQueue<>(); // min-heap
        for (int n : nums) {
            heap.offer(n);
            if (heap.size() > k) heap.poll(); // drop the smallest
        }
        return heap.peek();
    }
}