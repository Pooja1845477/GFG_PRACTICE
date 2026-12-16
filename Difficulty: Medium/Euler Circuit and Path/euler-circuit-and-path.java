class Solution {
    public int isEulerCircuit(ArrayList<ArrayList<Integer>> adj) {
        int V = adj.size();
        boolean[] visited = new boolean[V];

        int start = -1;

        for (int i = 0; i < V; i++) {
            if (adj.get(i).size() > 0) {
                start = i;
                break;
            }
        }

        if (start == -1) return 2;

        dfs(start, adj, visited);

        int odd = 0;

        for (int i = 0; i < V; i++) {
            if (adj.get(i).size() > 0 && !visited[i]) {
                return 0;
            }

            if (adj.get(i).size() % 2 != 0) {
                odd++;
            }
        }

        if (odd == 0) return 2;
        if (odd == 2) return 1;

        return 0;
    }

    private void dfs(int node, ArrayList<ArrayList<Integer>> adj,
                     boolean[] visited) {
        visited[node] = true;

        for (int next : adj.get(node)) {
            if (!visited[next]) {
                dfs(next, adj, visited);
            }
        }
    }
}