
class Solution {

    static int[] dp;

    public int solve(int n) {

        if (n == 1) {
            return 1;
        }

        if (dp[n] != -1) {
            return dp[n];
        }

        int ans = 0;

        for (int i = 1; i < n; i++) {

            int breakNow = i * (n - i);

            int breakFurther = i * solve(n - i);

            ans = Math.max(ans, Math.max(breakNow, breakFurther));
        }

        return dp[n] = ans;
    }

    public int integerBreak(int n) {

        dp = new int[n + 1];
        Arrays.fill(dp, -1);

        return solve(n);
    }
}


// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna