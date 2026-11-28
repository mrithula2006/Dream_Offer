
import java.util.*;

class Solution {
    public long countNonDecreasingSubarrays(int[] nums, int k) {
        int n = nums.length;

        Deque<Integer> deque = new ArrayDeque<>();

        long ans = 0;
        long cost = 0;
        int r = n - 1;

        for (int l = n - 1; l >= 0; l--) {
            int x = nums[l];

            while (!deque.isEmpty() &&
                   nums[deque.peekLast()] <= x) {

                int s = deque.pollLast();

                int end = deque.isEmpty()
                        ? r + 1
                        : deque.peekLast();

                cost += (long) (end - s) * (x - nums[s]);
            }

            deque.offerLast(l);

            while (cost > k) {
                cost -= nums[deque.peekFirst()] - nums[r];

                if (deque.peekFirst() == r) {
                    deque.pollFirst();
                }

                r--;
            }

            ans += r - l + 1;
        }

        return ans;
    }
}
