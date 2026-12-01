class Solution {
    public int carFleet(int target, int[] position, int[] speed) {
        int n = position.length;
        int[][] cars = new int[n][2];
        for (int i = 0; i < n; i++) {
            cars[i][0] = position[i];
            cars[i][1] = speed[i];
        }

        // closest to target first
        Arrays.sort(cars, (a, b) -> b[0] - a[0]);

        int fleets = 0;
        double lead = 0; // arrival time of the fleet ahead

        for (int[] c : cars) {
            double time = (double) (target - c[0]) / c[1];
            if (time > lead) { // can't catch the fleet ahead
                fleets++;
                lead = time;
            }
        }
        return fleets;
    }
}