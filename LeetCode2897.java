import java.util.*;

class Solution {
    public int maxSum(List<Integer> nums, int k) {
        final long MOD = 1_000_000_007L;
        int[] bits = new int[31];
        for (int x : nums) {
            for (int b = 0; b < 31; b++) {
                if ((x >> b & 1) == 1) bits[b]++;
            }
        }
        long total = 0;
        for (int t = 0; t < k; t++) {
            long value = 0;
            for (int b = 0; b < 31; b++) {
                if (bits[b] > 0) {
                    value |= 1L << b;
                    bits[b]--;
                }
            }
            total = (total + value % MOD * (value % MOD)) % MOD;
        }
        return (int) total;
    }
}
