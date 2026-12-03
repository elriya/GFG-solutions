import java.util.ArrayList;

class Solution {
    public boolean graphColoring(ArrayList<ArrayList<Integer>> adj, int m) {
        int v = adj.size();
        int[] color = new int[v];
        return solve(0, v, m, adj, color);
    }

    private boolean solve(int u, int v, int m, ArrayList<ArrayList<Integer>> adj, int[] color) {
        if (u == v) {
            return true;
        }

        for (int c = 1; c <= m; c++) {
            if (isSafe(u, c, adj, color)) {
                color[u] = c;
                if (solve(u + 1, v, m, adj, color)) {
                    return true;
                }
                color[u] = 0;
            }
        }

        return false;
    }

    private boolean isSafe(int u, int c, ArrayList<ArrayList<Integer>> adj, int[] color) {
        for (int neighbor : adj.get(u)) {
            if (color[neighbor] == c) {
                return false;
            }
        }
        return true;
    }
}