class Solution {
    public boolean checkPath(ArrayList<ArrayList<Integer>> adj, int u, int v) {
                int V = adj.size();

                boolean[] visited = new boolean[V];

                return dfs(adj, u, v, visited);
            }

            private boolean dfs(ArrayList<ArrayList<Integer>> adj, int u, int v, boolean[] visited) {
                if (u == v) {
                    return true;
                }

                visited[u] = true;

                for (int neighbor : adj.get(u)) {
                    if (!visited[neighbor]) {
                        if (dfs(adj, neighbor, v, visited)) {
                            return true;
                        }
                    }
                }

                return false;
            }
        }