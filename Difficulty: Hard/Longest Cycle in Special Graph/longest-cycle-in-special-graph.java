class Solution {
    public int longestCycle(ArrayList<ArrayList<Integer>> adj) {

               int V = adj.size();

               boolean[] visited = new boolean[V];
               int[] pathIndex = new int[V];

               Arrays.fill(pathIndex, -1);

               int ans = -1;

               for (int i = 0; i < V; i++) {

                   if (visited[i]) {
                       continue;
                   }

                   ArrayList<Integer> path = new ArrayList<>();
                   int node = i;

                   while (node != -1 && !visited[node]) {

                       visited[node] = true;
                       pathIndex[node] = path.size();

                       path.add(node);

                       if (adj.get(node).isEmpty()) {
                           node = -1;
                       } else {
                           node = adj.get(node).get(0);
                       }
                   }

                   if (node != -1 && pathIndex[node] != -1) {
                       int cycleLength = path.size() - pathIndex[node];
                       ans = Math.max(ans, cycleLength);
                   }

                   for (int x : path) {
                       pathIndex[x] = -1;
                   }
               }

               return ans;
           }
      
}