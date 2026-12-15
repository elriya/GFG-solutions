import java.util.*;

class Solution {
    public int nodeLevel(ArrayList<ArrayList<Integer>> adj, int x) {
        int v = adj.size();
        if (x < 0 || x >= v) {
            return -1;
        }
        if (x == 0) {
            return 0;
        }

        boolean[] visited = new boolean[v];
        Queue<Integer> queue = new ArrayDeque<>();

        visited[0] = true;
        queue.offer(0);
        int level = 0;

        while (!queue.isEmpty()) {
            int size = queue.size();
            for (int i = 0; i < size; i++) {
                int curr = queue.poll();
                if (curr == x) {
                    return level;
                }
                for (int nxt : adj.get(curr)) {
                    if (!visited[nxt]) {
                        visited[nxt] = true;
                        queue.offer(nxt);
                    }
                }
            }
            level++;
        }

        return -1;
    }
}