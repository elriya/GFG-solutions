class Solution {
    public int[] bitonicArray(int n, int l, int r) {
        long k = (long) r - l + 1;

        if (n < 3 || n > 2 * k - 1) {
            return new int[]{-1};
        }

        int inc = (int) Math.max(2L, n + 1 - k);
        int[] res = new int[n];

        int start = r - inc + 1;
        for (int i = 0; i < inc; i++) {
            res[i] = start + i;
        }

        int val = r - 1;
        for (int i = inc; i < n; i++) {
            res[i] = val--;
        }

        return res;
    }
}