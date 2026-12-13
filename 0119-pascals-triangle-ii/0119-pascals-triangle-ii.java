class Solution {

    public List<Integer> getRow(int row) {
        List<Integer> list = new ArrayList<>();
    
          long ans= 1;
        for(int i=0; i<= row; i++){
            list.add((int) ans);

            ans = ans * (row-i)/(i+1);
        }

        return list;
        
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna