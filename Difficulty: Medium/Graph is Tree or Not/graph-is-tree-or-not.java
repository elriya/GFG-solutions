class Solution {
    public boolean isTree(int V, int[][] edges) {
        if (edges.length != V - 1) {
            return false;
        }

        int[] parent = new int[V];
        int[] rank = new int[V];
        for (int i = 0; i < V; i++) {
            parent[i] = i;
        }

        for (int[] edge : edges) {
            int u = edge[0];
            int v = edge[1];

            if (u == v) {
                return false; 
            }

            int rootU = find(parent, u);
            int rootV = find(parent, v);

            if (rootU == rootV) {
                return false; 
            }

            union(parent, rank, rootU, rootV);
        }

        return true;
    }

    private int find(int[] parent, int x) {
        if (parent[x] != x) {
            parent[x] = find(parent, parent[x]);
        }
        return parent[x];
    }

    private void union(int[] parent, int[] rank, int rootU, int rootV) {
        if (rank[rootU] < rank[rootV]) {
            parent[rootU] = rootV;
        } else if (rank[rootU] > rank[rootV]) {
            parent[rootV] = rootU;
        } else {
            parent[rootV] = rootU;
            rank[rootU]++;
        }
    }
}