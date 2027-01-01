import java.util.*;

class Solution {
    public int minDecreasingSub(ArrayList<Integer> arr) {
        List<Integer> tails = new ArrayList<>();

        for (int x : arr) {
            int left = 0;
            int right = tails.size();
            while (left < right) {
                int mid = left + (right - left) / 2;
                if (tails.get(mid) <= x) {
                    left = mid + 1;
                } else {
                    right = mid;
                }
            }

            if (left == tails.size()) {
                tails.add(x);
            } else {
                tails.set(left, x);
            }
        }

        return tails.size();
    }
}