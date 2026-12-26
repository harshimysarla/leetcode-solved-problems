class Solution {
    public int minSpeedOnTime(int[] dist, double hour) {
        int n = dist.length;
        if (hour <= n - 1) {
            return -1;
        }

        int low = 1;
        int high = 10000000;

        while (low < high) {
            int mid = low + (high - low) / 2;

            double time = 0;

            for (int i = 0; i < n; i++) {
                if (i == n - 1) {
                    time += (double) dist[i] / mid;
                } else {
                    time += Math.ceil((double) dist[i] / mid);
                }
            }

            if (time <= hour) {
                high = mid;
            } else {
                low = mid + 1;
            }
        }

        return low;
    }
}