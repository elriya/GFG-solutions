class Solution {
    public int[] pointCounts(int n, int[][] intervals) {
        int[] diff = new int[n + 1];

        for (int[] interval : intervals) {
            int l = interval[0];
            int r = interval[1];
            int count = interval[2];

            diff[l] += count;
            if (r + 1 < n) {
                diff[r + 1] -= count;
            }
        }

        int[] result = new int[n];
        int runningSum = 0;
        for (int i = 0; i < n; i++) {
            runningSum += diff[i];
            result[i] = runningSum;
        }

        return result;
    }
}