import java.util.*;

class Solution {
    private static final long M1 = 1_000_000_007L, M2 = 998_244_353L, B1 = 911_382_323L, B2 = 972_663_749L;

    public int smallestUniqueSubarray(int[] nums) {
        int n = nums.length;
        int[] ranks = compress(nums);
        long[] h1 = new long[n + 1], h2 = new long[n + 1], p1 = new long[n + 1], p2 = new long[n + 1];
        p1[0] = p2[0] = 1;
        for (int i = 0; i < n; i++) {
            h1[i + 1] = (h1[i] * B1 + ranks[i]) % M1;
            h2[i + 1] = (h2[i] * B2 + ranks[i]) % M2;
            p1[i + 1] = p1[i] * B1 % M1;
            p2[i + 1] = p2[i] * B2 % M2;
        }
        int lo = 1, hi = n;
        while (lo < hi) {
            int mid = (lo + hi) / 2;
            if (hasUnique(mid, n, h1, h2, p1, p2)) hi = mid;
            else lo = mid + 1;
        }
        return lo;
    }

    private boolean hasUnique(int len, int n, long[] h1, long[] h2, long[] p1, long[] p2) {
        Map<Long, Integer> count = new HashMap<>();
        for (int i = 0; i + len <= n; i++) {
            long a = ((h1[i + len] - h1[i] * p1[len]) % M1 + M1) % M1;
            long b = ((h2[i + len] - h2[i] * p2[len]) % M2 + M2) % M2;
            count.merge(a * M2 + b, 1, Integer::sum);
        }
        for (int c : count.values()) if (c == 1) return true;
        return false;
    }

    private int[] compress(int[] nums) {
        int[] sorted = nums.clone();
        Arrays.sort(sorted);
        int[] ranks = new int[nums.length];
        for (int i = 0; i < nums.length; i++) ranks[i] = Arrays.binarySearch(sorted, nums[i]) + 1;
        return ranks;
    }
}
