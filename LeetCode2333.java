class Solution {
    public long minSumSquareDiff(int[] nums1, int[] nums2, int k1, int k2) {
        int n = nums1.length, max = 0;
        long k = (long) k1 + k2, total = 0;
        int[] d = new int[n];
        for (int i = 0; i < n; i++) {
            d[i] = Math.abs(nums1[i] - nums2[i]);
            max = Math.max(max, d[i]);
            total += d[i];
        }
        if (total <= k) return 0;
        long[] cnt = new long[max + 1];
        for (int x : d) cnt[x]++;
        for (int v = max; v > 0 && k > 0; v--) {
            if (cnt[v] <= k) {
                k -= cnt[v];
                cnt[v - 1] += cnt[v];
                cnt[v] = 0;
            } else {
                cnt[v] -= k;
                cnt[v - 1] += k;
                k = 0;
            }
        }
        long sum = 0;
        for (int v = 1; v <= max; v++) sum += cnt[v] * v * v;
        return sum;
    }
}
