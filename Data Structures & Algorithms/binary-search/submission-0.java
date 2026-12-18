class Solution {
    public int search(int[] nums, int target) {
        int left = 0, right = nums.length - 1;

        while (left <= right) {
            int mid = left + (right - left) / 2; // avoids overflow

            if (nums[mid] == target) return mid;
            else if (nums[mid] < target) left = mid + 1;  // target is in the right half
            else right = mid - 1;                          // target is in the left half
        }
        return -1;
    }
}