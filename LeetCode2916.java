class Solution {
    private long[] slope;
    private long[] offset;

    public int sumCounts(int[] nums) {
        int mod = 1_000_000_007;
        int n = nums.length;
        slope = new long[n + 2];
        offset = new long[n + 2];
        Map<Integer, Integer> last = new HashMap<>();
        long squares = 0;
        long total = 0;
        for (int right = 1; right <= n; right++) {
            int value = nums[right - 1];
            int left = last.getOrDefault(value, 0) + 1;
            long rangeSum = prefixSum(right) - prefixSum(left - 1);
            squares = (squares + 2 * rangeSum + (right - left + 1)) % mod;
            total = (total + squares) % mod;
            addOne(left, right);
            last.put(value, right);
        }
        return (int) total;
    }

    private void addOne(int left, int right) {
        update(left, 1, left - 1);
        update(right + 1, -1, -right);
    }

    private void update(int index, long slopeDelta, long offsetDelta) {
        for (int i = index; i < slope.length; i += i & -i) {
            slope[i] += slopeDelta;
            offset[i] += offsetDelta;
        }
    }

    private long prefixSum(int index) {
        long slopeSum = 0;
        long offsetSum = 0;
        for (int i = index; i > 0; i -= i & -i) {
            slopeSum += slope[i];
            offsetSum += offset[i];
        }
        return slopeSum * index - offsetSum;
    }
}
