class Solution {
    public int longestArithmetic(int[] nums) {
        int n = nums.length;
        if (n <= 3) return n;
        int[] left = new int[n];
        int[] right = new int[n];
        left[0] = 1;
        left[1] = 2;
        for (int i = 2; i < n; i++) {
            left[i] = diff(nums, i) == diff(nums, i - 1) ? left[i - 1] + 1 : 2;
        }
        right[n - 1] = 1;
        right[n - 2] = 2;
        for (int i = n - 3; i >= 0; i--) {
            right[i] = diff(nums, i + 1) == diff(nums, i + 2) ? right[i + 1] + 1 : 2;
        }
        int best = 3;
        for (int i = 0; i < n; i++) {
            best = Math.max(best, left[i]);
            if (i + 1 < n) best = Math.max(best, left[i] + 1);
            if (i > 0) best = Math.max(best, right[i] + 1);
        }
        for (int p = 1; p < n - 1; p++) {
            long gap = (long) nums[p + 1] - nums[p - 1];
            if (gap % 2 != 0) continue;
            long d = gap / 2;
            int l = (p - 1 >= 1 && diff(nums, p - 1) == d) ? left[p - 1] : 1;
            int r = (p + 2 < n && diff(nums, p + 2) == d) ? right[p + 1] : 1;
            best = Math.max(best, l + 1 + r);
        }
        return Math.min(best, n);
    }

    private long diff(int[] nums, int i) {
        return (long) nums[i] - nums[i - 1];
    }
}
