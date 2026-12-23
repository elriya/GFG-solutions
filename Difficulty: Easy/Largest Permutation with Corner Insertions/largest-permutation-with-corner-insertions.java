import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Deque;

class Solution {
    public ArrayList<Integer> largestPermutation(int[] arr) {
        Deque<Integer> deque = new ArrayDeque<>();

        for (int num : arr) {
            if (deque.isEmpty() || num >= deque.peekFirst()) {
                deque.addFirst(num);
            } else {
                deque.addLast(num);
            }
        }

        return new ArrayList<>(deque);
    }
}