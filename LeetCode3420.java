import java.util.*;

class Solution {
    public long countNonDecreasingSubarrays(int[] nums, int k) {
        int n = nums.length;
        Deque<long[]> blocks = new ArrayDeque<>();
        long cost = 0, count = 0;
        int r = n - 1;
        for (int l = n - 1; l >= 0; l--) {
            long v = nums[l], size = 1;
            while (!blocks.isEmpty() && blocks.peekFirst()[0] <= v) {
                long[] b = blocks.pollFirst();
                cost += (v - b[0]) * b[1];
                size += b[1];
            }
            blocks.addFirst(new long[]{v, size});
            while (cost > k) {
                long[] last = blocks.peekLast();
                cost -= last[0] - nums[r];
                if (--last[1] == 0) blocks.pollLast();
                r--;
            }
            count += r - l + 1;
        }
        return count;
    }
}
