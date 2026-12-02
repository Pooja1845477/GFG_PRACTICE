class Solution {
    public boolean isBipartite(ArrayList<ArrayList<Integer>> adj) {

                int V = adj.size();

                // -1 means uncolored, 0 and 1 are the two colors
                int[] color = new int[V];
                Arrays.fill(color, -1);

                Queue<Integer> queue = new ArrayDeque<>();

                // Check every connected component
                for (int i = 0; i < V; i++) {

                    if (color[i] == -1) {

                        color[i] = 0;
                        queue.offer(i);

                        while (!queue.isEmpty()) {

                            int node = queue.poll();

                            // Visit all adjacent vertices
                            for (int neighbor : adj.get(node)) {

                                // If neighbor is not colored
                                if (color[neighbor] == -1) {

                                    // Give the opposite color
                                    color[neighbor] = 1 - color[node];

                                    queue.offer(neighbor);
                                }

                                // If adjacent vertices have same color
                                else if (color[neighbor] == color[node]) {
                                    return false;
                                }
                            }
                        }
                    }
                }

                return true;
            }
        }