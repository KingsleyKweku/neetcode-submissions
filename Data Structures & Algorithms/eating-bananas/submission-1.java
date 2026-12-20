class Solution {
    public int minEatingSpeed(int[] piles, int h) {
        int lo = 1, hi = 0;
        for (int p : piles) hi = Math.max(hi, p);

        while (lo < hi) {
            int k = lo + (hi - lo) / 2;
            long hours = 0;
            for (int p : piles) {
                hours += (p + k - 1) / k;   // ceil(p / k)
            }
            if (hours <= h) hi = k;   // fast enough, so try slower
            else lo = k + 1;          // too slow, so eat faster
        }
        return lo;
    }
}