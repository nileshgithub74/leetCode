class Solution {
    public void bfs(List<List<Integer>> adjlist, int source, boolean[] visited){
     
     Queue<Integer> q = new LinkedList<>();
     q.add(source);
     visited[source] = true;

     while(!q.isEmpty()){
        int curr = q.remove();

        for(int neigh : adjlist.get(curr)){
            if(!visited[neigh]){
                visited[neigh] = true;
                q.add(neigh);
            }
        }
     }


    }

    public int findCircleNum(int[][] isConnected) {
        int V = isConnected.length;
        List<List<Integer>> adjlist = new ArrayList<>();

        for(int i=0; i< V; i++){
            adjlist.add(new ArrayList<>());
        }

        for(int i=0; i< V; i++){
            for(int j=0; j <V; j++){
                if(isConnected[i][j] == 1 && i != j){
                    adjlist.get(i).add(j);
                }
            }
        }

        boolean[] visited = new boolean[V+1];
        int count =0;

        for(int i=0; i< V; i++){
            if(!visited[i]){
                count++;
                bfs(adjlist, i, visited);
            }
        }

        return count;
        
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna