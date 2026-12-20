class Solution {
    public int longCommSubstr(String s1, String s2) {
        int n = s1.length();
        int m = s2.length();
        if (n == 0 || m == 0) {
            return 0;
        }

        if (n < m) {
            String temp = s1;
            s1 = s2;
            s2 = temp;
            int tmpLen = n;
            n = m;
            m = tmpLen;
        }

        int[] dp = new int[m + 1];
        int maxLen = 0;

        for (int i = 1; i <= n; i++) {
            char c1 = s1.charAt(i - 1);
            for (int j = m; j >= 1; j--) {
                if (c1 == s2.charAt(j - 1)) {
                    dp[j] = 1 + dp[j - 1];
                    if (dp[j] > maxLen) {
                        maxLen = dp[j];
                    }
                } else {
                    dp[j] = 0;
                }
            }
        }

        return maxLen;
    }
}