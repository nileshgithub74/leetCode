class Solution {
    public int maxProduct(int[] arr) {
        int n =  arr.length;
          int maxproduct = Integer.MIN_VALUE;

        for(int i=0; i < n; i++){
            int product =1;
            for(int j =i; j < n; j++){
                product *= arr[j];
               
            maxproduct = Math.max(maxproduct, product);
            }
        }
        return maxproduct;
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna