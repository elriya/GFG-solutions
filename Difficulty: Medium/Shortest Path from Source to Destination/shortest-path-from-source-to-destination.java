import java.util.*;

class Solution {
    private ArrayList<ArrayList<Integer>> getNeighbors(
            ArrayList<ArrayList<ArrayList<Integer>>> adj, int u, boolean offsetByOne) {
        int idx = offsetByOne ? u - 1 : u;
        if (idx < 0 || idx >= adj.size()) {
            return null;
        }
        return adj.get(idx);
    }

    public ArrayList<Integer> shortestPath(ArrayList<ArrayList<ArrayList<Integer>>> adj,
                                           int src, int dest) {
        int n = adj.size();
        int maxVertex = Math.max(n, Math.max(src, dest));
        for (int i = 0; i < n; i++) {
            for (ArrayList<Integer> edge : adj.get(i)) {
                if (edge.get(0) > maxVertex) {
                    maxVertex = edge.get(0);
                }
            }
        }

        boolean offsetByOne = (n == maxVertex);

        long INF = Long.MAX_VALUE / 4;
        long[] dist = new long[maxVertex + 1];
        Arrays.fill(dist, INF);

        PriorityQueue<long[]> pq = new PriorityQueue<>(Comparator.comparingLong(a -> a[0]));
        dist[dest] = 0;
        pq.offer(new long[]{0L, dest});

        while (!pq.isEmpty()) {
            long[] top = pq.poll();
            long d = top[0];
            int u = (int) top[1];

            if (d > dist[u]) continue;

            ArrayList<ArrayList<Integer>> neighbors = getNeighbors(adj, u, offsetByOne);
            if (neighbors == null) continue;

            for (ArrayList<Integer> edge : neighbors) {
                int v = edge.get(0);
                long w = edge.get(1);
                if (dist[u] + w < dist[v]) {
                    dist[v] = dist[u] + w;
                    pq.offer(new long[]{dist[v], v});
                }
            }
        }

        ArrayList<Integer> path = new ArrayList<>();
        if (dist[src] == INF) {
            path.add(-1);
            return path;
        }

        int cur = src;
        path.add(cur);
        while (cur != dest) {
            ArrayList<ArrayList<Integer>> neighbors = getNeighbors(adj, cur, offsetByOne);
            int nextVertex = -1;
            if (neighbors != null) {
                for (ArrayList<Integer> edge : neighbors) {
                    int v = edge.get(0);
                    long w = edge.get(1);
                    if (dist[v] != INF && dist[cur] == w + dist[v]) {
                        if (nextVertex == -1 || v < nextVertex) {
                            nextVertex = v;
                        }
                    }
                }
            }
            if (nextVertex == -1) {
                path.clear();
                path.add(-1);
                return path;
            }
            cur = nextVertex;
            path.add(cur);
        }

        return path;
    }
}