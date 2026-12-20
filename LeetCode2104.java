class Solution {
    public long subArrayRanges(int[] nums) {
        return sumOf(nums, true) - sumOf(nums, false);
    }

    private long sumOf(int[] nums, boolean max) {
        int n = nums.length;
        int[] stack = new int[n + 1];
        int top = -1;
        long total = 0;
        for (int i = 0; i <= n; i++) {
            while (top >= 0 && (i == n || (max ? nums[stack[top]] <= nums[i] : nums[stack[top]] >= nums[i]))) {
                int mid = stack[top--];
                int left = top >= 0 ? stack[top] : -1;
                total += (long) nums[mid] * (mid - left) * (i - mid);
            }
            stack[++top] = i;
        }
        return total;
    }
}
