class Solution {
    public int countSCC(ArrayList<ArrayList<Integer>> adj) {
        int n = adj.size();
        boolean[] visited = new boolean[n];
        Deque<Integer> finishStack = new ArrayDeque<>();

        for (int i = 0; i < n; i++) {
            if (!visited[i]) {
                dfsFinishOrder(i, adj, visited, finishStack);
            }
        }

        ArrayList<ArrayList<Integer>> transpose = new ArrayList<>(n);
        for (int i = 0; i < n; i++) {
            transpose.add(new ArrayList<>());
        }
        for (int u = 0; u < n; u++) {
            for (int v : adj.get(u)) {
                transpose.get(v).add(u);
            }
        }

        Arrays.fill(visited, false);
        int sccCount = 0;

        while (!finishStack.isEmpty()) {
            int node = finishStack.pop();
            if (!visited[node]) {
                sccCount++;
                dfsTranspose(node, transpose, visited);
            }
        }

        return sccCount;
    }

    private void dfsFinishOrder(
            int u,
            ArrayList<ArrayList<Integer>> adj,
            boolean[] visited,
            Deque<Integer> finishStack) {
        visited[u] = true;
        for (int v : adj.get(u)) {
            if (!visited[v]) {
                dfsFinishOrder(v, adj, visited, finishStack);
            }
        }
        finishStack.push(u);
    }

    private void dfsTranspose(
            int u,
            ArrayList<ArrayList<Integer>> transpose,
            boolean[] visited) {
        visited[u] = true;
        for (int v : transpose.get(u)) {
            if (!visited[v]) {
                dfsTranspose(v, transpose, visited);
            }
        }
    }
}