import java.util.ArrayList;

class Solution {
    public boolean isCyclic(ArrayList<ArrayList<Integer>> adj) {
        int v = adj.size();
        int[] state = new int[v]; 

        for (int i = 0; i < v; i++) {
            if (state[i] == 0 && dfs(i, adj, state)) {
                return true;
            }
        }
        return false;
    }

    private boolean dfs(int u, ArrayList<ArrayList<Integer>> adj, int[] state) {
        state[u] = 1;

        for (int next : adj.get(u)) {
            if (state[next] == 1) {
                return true;
            }
            if (state[next] == 0 && dfs(next, adj, state)) {
                return true;
            }
        }

        state[u] = 2;
        return false;
    }
}