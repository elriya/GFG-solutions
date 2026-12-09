import java.util.*;

class Solution {
    public int findMinCycle(ArrayList<ArrayList<ArrayList<Integer>>> adj) {
        int n = adj.size();
        int minCycle = Integer.MAX_VALUE;

        for (int u = 0; u < n; u++) {
            for (ArrayList<Integer> edge : adj.get(u)) {
                int v = edge.get(0);
                int w = edge.get(1);

                if (u > v) {
                    continue;
                }

                int shortestPath = dijkstraSkipEdge(n, adj, u, v);
                if (shortestPath != Integer.MAX_VALUE) {
                    minCycle = Math.min(minCycle, shortestPath + w);
                }
            }
        }

        return minCycle == Integer.MAX_VALUE ? -1 : minCycle;
    }

    private int dijkstraSkipEdge(int n, ArrayList<ArrayList<ArrayList<Integer>>> adj, int src, int dest) {
        int[] dist = new int[n];
        Arrays.fill(dist, Integer.MAX_VALUE);
        dist[src] = 0;

        PriorityQueue<int[]> pq = new PriorityQueue<>(Comparator.comparingInt(a -> a[1]));
        pq.offer(new int[]{src, 0});

        while (!pq.isEmpty()) {
            int[] curr = pq.poll();
            int u = curr[0];
            int d = curr[1];

            if (d > dist[u]) {
                continue;
            }
            if (u == dest) {
                return d;
            }

            for (ArrayList<Integer> edge : adj.get(u)) {
                int v = edge.get(0);
                int w = edge.get(1);

                if ((u == src && v == dest) || (u == dest && v == src)) {
                    continue;
                }

                if (dist[u] != Integer.MAX_VALUE && dist[u] + w < dist[v]) {
                    dist[v] = dist[u] + w;
                    pq.offer(new int[]{v, dist[v]});
                }
            }
        }

        return dist[dest];
    }
}