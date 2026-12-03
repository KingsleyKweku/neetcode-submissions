class Solution {
    public int findDuplicate(int[] nums) {
        int slow = 0, fast = 0;

        // Phase 1: move until slow and fast meet inside the cycle
        do {
            slow = nums[slow];
            fast = nums[nums[fast]];
        } while (slow != fast);

        // Phase 2: find where the cycle starts (that's the duplicate)
        int slow2 = 0;
        while (slow != slow2) {
            slow = nums[slow];
            slow2 = nums[slow2];
        }
        return slow;
    }
}