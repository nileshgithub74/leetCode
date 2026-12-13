class Solution {
    public List<Integer> spiralOrder(int[][] matrix) {
        int m = matrix.length;
        int n = matrix[0].length;
        List<Integer> list = new ArrayList<>();

        int top = 0;
        int left = 0;

        int right = n - 1;
        int bottom = m - 1;

        while (top <= bottom && left <= right) {
            
            for(int j=left ; j<= right; j++){
            list.add(matrix[top][j]);
            }
            top++;

        for(int i= top ; i<= bottom ; i++){
            list.add(matrix[i][right]);
        }
           right--;

       
      if(top <= bottom){
         
        for(int j = right ; j >= left; j--){
            list.add(matrix[bottom][j]);
        } 
       }
        bottom--;

         if(left<= right){
             for(int i = bottom ; i>= top; i--){
            list.add(matrix[i][left]);
        }
         }
        left++;
        

        }
        return list;
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna