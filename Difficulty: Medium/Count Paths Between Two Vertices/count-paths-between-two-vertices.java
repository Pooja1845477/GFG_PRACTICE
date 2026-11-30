class Solution {
    public int countPaths(ArrayList<ArrayList<Integer>> adj, int u, int v) {

                int n = adj.size();
                int MOD = 1000000007;

                int[] indegree = new int[n];
                int[] dp = new int[n];

                // Calculate indegree of every vertex
                for (int i = 0; i < n; i++) {
                    for (int neighbor : adj.get(i)) {
                        indegree[neighbor]++;
                    }
                }

                // Topological sorting using Kahn's algorithm
                Queue<Integer> queue = new LinkedList<>();

                for (int i = 0; i < n; i++) {
                    if (indegree[i] == 0) {
                        queue.add(i);
                    }
                }

                ArrayList<Integer> topo = new ArrayList<>();

                while (!queue.isEmpty()) {

                    int node = queue.poll();

                    topo.add(node);

                    for (int neighbor : adj.get(node)) {

                        indegree[neighbor]--;

                        if (indegree[neighbor] == 0) {
                            queue.add(neighbor);
                        }
                    }
                }

                // Initially, one path exists from u to itself
                dp[u] = 1;

                // Count paths using topological order
                for (int node : topo) {

                    for (int neighbor : adj.get(node)) {

                        dp[neighbor] = (int) (
                            (dp[neighbor] + (long) dp[node]) % MOD
                        );
                    }
                }

                return dp[v];
        
    }
}