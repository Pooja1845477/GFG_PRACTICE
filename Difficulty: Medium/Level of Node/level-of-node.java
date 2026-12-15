class Solution {
    public int nodeLevel(ArrayList<ArrayList<Integer>> adj, int x) {
        int V = adj.size();

        boolean[] visited = new boolean[V];
        Queue<Integer> q = new LinkedList<>();

        int[] level = new int[V];
        Arrays.fill(level, -1);

        q.add(0);
        visited[0] = true;
        level[0] = 0;

        while (!q.isEmpty()) {
            int node = q.poll();

            if (node == x) {
                return level[node];
            }

            for (int neighbor : adj.get(node)) {
                if (!visited[neighbor]) {
                    visited[neighbor] = true;
                    level[neighbor] = level[node] + 1;
                    q.add(neighbor);
                }
            }
        }

        return -1;
    }
}