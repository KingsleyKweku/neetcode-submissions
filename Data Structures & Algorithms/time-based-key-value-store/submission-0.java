class TimeMap {
    private Map<String, List<Pair>> map;

    private static class Pair {
        int time;
        String value;
        Pair(int time, String value) { this.time = time; this.value = value; }
    }

    public TimeMap() {
        map = new HashMap<>();
    }

    public void set(String key, String value, int timestamp) {
        map.computeIfAbsent(key, k -> new ArrayList<>()).add(new Pair(timestamp, value));
    }

    public String get(String key, int timestamp) {
        List<Pair> list = map.get(key);
        if (list == null) return "";

        int lo = 0, hi = list.size() - 1;
        String res = "";
        while (lo <= hi) {
            int mid = lo + (hi - lo) / 2;
            if (list.get(mid).time <= timestamp) {
                res = list.get(mid).value;  // valid; look for a later one
                lo = mid + 1;
            } else {
                hi = mid - 1;
            }
        }
        return res;
    }
}