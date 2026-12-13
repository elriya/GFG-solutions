import java.util.*;

class Solution {
    public int longestCycle(ArrayList<ArrayList<Integer>> adj) {
        int n = adj.size();
        int[] visSource = new int[n];
        int[] step = new int[n];
        Arrays.fill(visSource, -1);

        int maxCycle = -1;

        for (int start = 0; start < n; start++) {
            if (visSource[start] != -1) {
                continue;
            }

            int curr = start;
            int s = 0;

            while (curr != -1 && !adj.get(curr).isEmpty()) {
                if (visSource[curr] == -1) {
                    visSource[curr] = start;
                    step[curr] = s++;
                    curr = adj.get(curr).get(0);
                } else if (visSource[curr] == start) {
                    maxCycle = Math.max(maxCycle, s - step[curr]);
                    break;
                } else {
                    break;
                }
            }
        }

        return maxCycle;
    }
}