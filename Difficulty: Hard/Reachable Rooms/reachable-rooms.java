import java.util.*;

class Solution {
    private int time = 0;
    private int sccCount = 0;
    private int[] disc, low, sccId;
    private boolean[] onStack;
    private Deque<Integer> stack = new ArrayDeque<>();
    private List<List<Integer>> adj;

    public int reachableRooms(int n, int gates[][]) {
        adj = new ArrayList<>(n + 1);
        for (int i = 0; i <= n; i++) {
            adj.add(new ArrayList<>());
        }
        for (int[] gate : gates) {
            adj.get(gate[0]).add(gate[1]);
        }

        disc = new int[n + 1];
        low = new int[n + 1];
        sccId = new int[n + 1];
        onStack = new boolean[n + 1];
        Arrays.fill(disc, -1);

        for (int i = 1; i <= n; i++) {
            if (disc[i] == -1) {
                tarjan(i);
            }
        }

        int[] sccSize = new int[sccCount];
        boolean[] hasOutgoing = new boolean[sccCount];

        for (int u = 1; u <= n; u++) {
            int su = sccId[u];
            sccSize[su]++;
            for (int v : adj.get(u)) {
                int sv = sccId[v];
                if (su != sv) {
                    hasOutgoing[su] = true;
                }
            }
        }

        int sinkCount = 0;
        int sinkSize = 0;
        for (int id = 0; id < sccCount; id++) {
            if (!hasOutgoing[id]) {
                sinkCount++;
                sinkSize = sccSize[id];
            }
        }

        return (sinkCount == 1) ? sinkSize : 0;
    }

    private void tarjan(int u) {
        disc[u] = low[u] = time++;
        stack.push(u);
        onStack[u] = true;

        for (int v : adj.get(u)) {
            if (disc[v] == -1) {
                tarjan(v);
                low[u] = Math.min(low[u], low[v]);
            } else if (onStack[v]) {
                low[u] = Math.min(low[u], disc[v]);
            }
        }

        if (low[u] == disc[u]) {
            while (true) {
                int node = stack.pop();
                onStack[node] = false;
                sccId[node] = sccCount;
                if (node == u) break;
            }
            sccCount++;
        }
    }
}