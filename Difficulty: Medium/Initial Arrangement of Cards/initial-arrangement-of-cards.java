import java.util.ArrayList;

class Solution {
    static class Fenwick {
        int n;
        int[] bit;
        int maxPow;

        Fenwick(int n) {
            this.n = n;
            this.bit = new int[n + 1];
            this.maxPow = Integer.highestOneBit(n);
            for (int i = 1; i <= n; i++) {
                bit[i]++;
                int parent = i + (i & -i);
                if (parent <= n) {
                    bit[parent] += bit[i];
                }
            }
        }

        void add(int idx, int delta) {
            for (; idx <= n; idx += idx & -idx) {
                bit[idx] += delta;
            }
        }

        int findByOrder(int target) {
            int idx = 0;
            int sum = 0;
            for (int step = maxPow; step > 0; step >>= 1) {
                int next = idx + step;
                if (next <= n && sum + bit[next] < target) {
                    sum += bit[next];
                    idx = next;
                }
            }
            return idx + 1;
        }
    }

    public ArrayList<Integer> rotation(int n) {
        int[] arr = new int[n];
        Fenwick fw = new Fenwick(n);

        int rem = n;
        int cur = 0; 

        for (int k = 1; k <= n; k++) {
            cur = (cur + k) % rem;
            int pos = fw.findByOrder(cur + 1); 
            arr[pos - 1] = k;
            fw.add(pos, -1);
            rem--;
        }

        ArrayList<Integer> ans = new ArrayList<>(n);
        for (int v : arr) {
            ans.add(v);
        }
        return ans;
    }
}