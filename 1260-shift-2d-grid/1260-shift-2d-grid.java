class Solution {
    public void reverse(int[][] grid, int i, int j){
        int n = grid[0].length;
        while(i < j){

            int r1 = i/n;
            int c1 = i%n;

            int r2 = j/n;
            int c2 = j%n;
            
            int temp = grid[r1][c1];
            grid[r1][c1] = grid[r2][c2];
            grid[r2][c2] = temp;
            i++;
            j--;

        }

    }
    public List<List<Integer>> shiftGrid(int[][] grid, int k) {
        List<List<Integer>> result = new ArrayList<>();
        int m = grid.length;
        int n = grid[0].length;

        int total =  m *n;
        k = k % total;

        reverse(grid, 0, total-1);
        reverse(grid,k, total-1);
        reverse(grid, 0, k-1);

        for (int i = 0; i < m; i++) {
            List<Integer> row = new ArrayList<>();
            for (int j = 0; j < n; j++) {
                 row.add(grid[i][j]);
            }
            result.add(row);
        }
        return result;

    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna