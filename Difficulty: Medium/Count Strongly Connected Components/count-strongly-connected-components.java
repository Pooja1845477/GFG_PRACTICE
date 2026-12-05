class Solution {

    void dfs(int node, ArrayList<ArrayList<Integer>> adj,
             boolean[] vis, Stack<Integer> st) {

        vis[node] = true;

        for (int it : adj.get(node)) {
            if (!vis[it]) {
                dfs(it, adj, vis, st);
            }
        }

        st.push(node);
    }

    void dfs2(int node, ArrayList<ArrayList<Integer>> adj,
              boolean[] vis) {

        vis[node] = true;

        for (int it : adj.get(node)) {
            if (!vis[it]) {
                dfs2(it, adj, vis);
            }
        }
    }

    public int countSCC(ArrayList<ArrayList<Integer>> adj) {

        int V = adj.size();

        boolean[] vis = new boolean[V];
        Stack<Integer> st = new Stack<>();

        // Step 1: First DFS
        for (int i = 0; i < V; i++) {
            if (!vis[i]) {
                dfs(i, adj, vis, st);
            }
        }

        // Step 2: Transpose graph
        ArrayList<ArrayList<Integer>> transpose = new ArrayList<>();

        for (int i = 0; i < V; i++) {
            transpose.add(new ArrayList<>());
        }

        for (int i = 0; i < V; i++) {
            for (int it : adj.get(i)) {
                transpose.get(it).add(i);
            }
        }

        // Step 3: Second DFS
        Arrays.fill(vis, false);

        int count = 0;

        while (!st.isEmpty()) {
            int node = st.pop();

            if (!vis[node]) {
                count++;
                dfs2(node, transpose, vis);
            }
        }

        return count;
    }
}