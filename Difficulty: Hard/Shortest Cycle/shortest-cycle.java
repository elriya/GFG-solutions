import java.util.*;

class Solution {
    public int shortCycle(ArrayList<ArrayList<Integer>> adj) {
        int n = adj.size();
        int ans = Integer.MAX_VALUE;

        for (int start = 0; start < n; start++) {
            int[] dist = new int[n];
            int[] parent = new int[n];
            Arrays.fill(dist, -1);
            Arrays.fill(parent, -1);

            Queue<Integer> q = new ArrayDeque<>();
            dist[start] = 0;
            q.offer(start);

            while (!q.isEmpty()) {
                int curr = q.poll();

                if (dist[curr] * 2 + 1 >= ans) {
                    break;
                }

                for (int nxt : adj.get(curr)) {
                    if (dist[nxt] == -1) {
                        dist[nxt] = dist[curr] + 1;
                        parent[nxt] = curr;
                        q.offer(nxt);
                    } else if (nxt != parent[curr]) {
                        int cycleLen = dist[curr] + dist[nxt] + 1;
                        if (cycleLen < ans) {
                            ans = cycleLen;
                        }
                    }
                }
            }
        }

        return ans == Integer.MAX_VALUE ? -1 : ans;
    }
}