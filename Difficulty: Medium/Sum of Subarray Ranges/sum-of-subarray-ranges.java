import java.util.ArrayDeque;
import java.util.Deque;

class Solution {
    public int subarrayRanges(int[] arr) {
        int n = arr.length;
        long sumMax = 0;
        long sumMin = 0;

        Deque<Integer> stack = new ArrayDeque<>();

        for (int i = 0; i <= n; i++) {
            int cur = (i == n) ? Integer.MAX_VALUE : arr[i];
            while (!stack.isEmpty() && arr[stack.peek()] <= cur) {
                int mid = stack.pop();
                int left = stack.isEmpty() ? -1 : stack.peek();
                long count = (long) (mid - left) * (i - mid);
                sumMax += count * arr[mid];
            }
            stack.push(i);
        }

        stack.clear();

        for (int i = 0; i <= n; i++) {
            int cur = (i == n) ? Integer.MIN_VALUE : arr[i];
            while (!stack.isEmpty() && arr[stack.peek()] >= cur) {
                int mid = stack.pop();
                int left = stack.isEmpty() ? -1 : stack.peek();
                long count = (long) (mid - left) * (i - mid);
                sumMin += count * arr[mid];
            }
            stack.push(i);
        }

        return (int) (sumMax - sumMin);
    }
}