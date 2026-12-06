class Solution {
    public ArrayList<ArrayList<Integer>> findAncestors(
        ArrayList<ArrayList<Integer>> adj) {

        int V = adj.size();

        ArrayList<ArrayList<Integer>> rev = new ArrayList<>();

        for (int i = 0; i < V; i++) {
            rev.add(new ArrayList<>());
        }

        // Reverse the graph
        for (int i = 0; i < V; i++) {
            for (int node : adj.get(i)) {
                rev.get(node).add(i);
            }
        }

        ArrayList<ArrayList<Integer>> ans = new ArrayList<>();

        for (int i = 0; i < V; i++) {
            ans.add(new ArrayList<>());
        }

        // Find ancestors using DFS
        for (int i = 0; i < V; i++) {
            boolean[] vis = new boolean[V];

            dfs(i, rev, vis);

            for (int j = 0; j < V; j++) {
                if (vis[j] && j != i) {
                    ans.get(i).add(j);
                }
            }
        }

        return ans;
    }

    void dfs(int node, ArrayList<ArrayList<Integer>> adj, boolean[] vis) {
        vis[node] = true;

        for (int next : adj.get(node)) {
            if (!vis[next]) {
                dfs(next, adj, vis);
            }
        }
    }
}