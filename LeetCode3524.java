class Solution {
    public long[] resultArray(int[] nums, int k) {
        long[] result = new long[k];
        long[] ending = new long[k];
        for (int num : nums) {
            int v = num % k;
            long[] next = new long[k];
            next[v]++;
            for (int r = 0; r < k; r++) {
                if (ending[r] > 0) next[(r * v) % k] += ending[r];
            }
            ending = next;
            for (int r = 0; r < k; r++) result[r] += ending[r];
        }
        return result;
    }
}
