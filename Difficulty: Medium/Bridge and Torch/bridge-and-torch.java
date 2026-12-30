import java.util.Arrays;

class Solution {
    public int minTime(int[] times) {
        int n = times.length;
        Arrays.sort(times);

        int total = 0;
        int i = n - 1;

        while (i >= 3) {
            int strategy1 = 2 * times[0] + times[i - 1] + times[i];
            int strategy2 = times[0] + 2 * times[1] + times[i];
            total += Math.min(strategy1, strategy2);
            i -= 2;
        }

        if (i == 2) {
            total += times[1] + times[0] + times[2];
        } else if (i == 1) {
            total += times[1];
        } else {
            total += times[0];
        }

        return total;
    }
}