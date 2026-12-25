class Solution {
    private static final long MOD = 1_000_000_007L;

    public int findNthTerm(int n, int[] arr) {
        int k = arr.length;
        long[] dp = new long[n + 1];

        long product = 1;
        for (int i = 0; i < k; i++) {
            dp[i] = arr[i] % MOD;
            product = (product * dp[i]) % MOD;
        }
        dp[k] = product;

        for (int i = k + 1; i <= n; i++) {
            long inv = modPow(dp[i - k - 1], MOD - 2);
            long sq = (dp[i - 1] * dp[i - 1]) % MOD;
            dp[i] = (sq * inv) % MOD;
        }

        return (int) dp[n];
    }

    private long modPow(long base, long exp) {
        long res = 1;
        base %= MOD;
        while (exp > 0) {
            if ((exp & 1) == 1) {
                res = (res * base) % MOD;
            }
            base = (base * base) % MOD;
            exp >>= 1;
        }
        return res;
    }
}