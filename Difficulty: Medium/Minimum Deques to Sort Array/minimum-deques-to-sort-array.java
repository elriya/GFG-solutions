import java.util.Arrays;

class Solution {
    public int minDeques(int[] arr) {
        int n = arr.length;
        int[] sorted = arr.clone();
        Arrays.sort(sorted);

        int[] rank = new int[n];
        for (int i = 0; i < n; i++) {
            rank[i] = Arrays.binarySearch(sorted, arr[i]);
        }

        boolean[] active = new boolean[n];
        int deques = 0;

        for (int r : rank) {
            boolean hasLeft = (r > 0 && active[r - 1]);
            boolean hasRight = (r + 1 < n && active[r + 1]);
            active[r] = true;

            if (!hasLeft && !hasRight) {
                deques++;
            }
        }

        return deques;
    }
}