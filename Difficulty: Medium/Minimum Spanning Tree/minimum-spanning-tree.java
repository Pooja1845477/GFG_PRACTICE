class Solution {
    public int primMST(ArrayList<ArrayList<ArrayList<Integer>>> adj) {

        int V = adj.size();

        PriorityQueue<int[]> pq = new PriorityQueue<>((a, b) -> a[0] - b[0]);

        boolean[] vis = new boolean[V];

        pq.add(new int[]{0, 0});

        int sum = 0;

        while (!pq.isEmpty()) {

            int[] curr = pq.poll();

            int wt = curr[0];
            int node = curr[1];

            if (vis[node]) {
                continue;
            }

            vis[node] = true;
            sum += wt;

            for (ArrayList<Integer> edge : adj.get(node)) {

                int adjNode = edge.get(0);
                int edgeWt = edge.get(1);

                if (!vis[adjNode]) {
                    pq.add(new int[]{edgeWt, adjNode});
                }
            }
        }

        return sum;
    }
}