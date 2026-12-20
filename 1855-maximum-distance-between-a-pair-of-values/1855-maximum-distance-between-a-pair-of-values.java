class Solution {
    public int maxDistance(int[] arr1, int[] arr2) {
        int m = arr1.length;
        int n = arr2.length;
        int i = 0;
        int j = 0;
        int max = 0;
        while (i < m && j < n) {
            if (i <= j && arr1[i] <= arr2[j]) {
                int dist = j - i;
                max = Math.max(max, dist);
                j++;
            } else {
                i++;
                if (i > j) {
                    j = i;
                }

            }

        }
        return max;

    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna