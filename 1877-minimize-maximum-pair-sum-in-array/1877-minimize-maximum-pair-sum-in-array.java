class Solution {
    public int minPairSum(int[] arr) {
        int n = arr.length;
        Arrays.sort(arr);

        int low =0;
        int high = n-1;
        int max = Integer.MIN_VALUE;
        

        while(low < high){
            int sum = arr[low] + arr[high];

            if( sum > max){
                max = sum;
            }
          
          low++;
          high--;
        }
        return max;
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna