class Solution {
    static int[] dp;

    public int solve(int i, int end, int[] arr) {
        if (i > end) {
            return 0;
        }
        if (dp[i] != -1) {
            return dp[i];
        }
        int take = solve(i + 2, end, arr) + arr[i];
        int notake = solve(i + 1, end, arr);

        return dp[i] = Math.max(take, notake);
    }

    public int rob(int[] nums) {
        int n = nums.length;

        if (n == 1) {
            return nums[0];
        }

        dp = new int[n + 1];
        Arrays.fill(dp, -1);

        int rob1 = solve(0, n - 2, nums);

        Arrays.fill(dp, -1);
        int rob2 = solve(1, n - 1, nums);

        return Math.max(rob1, rob2);

    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna