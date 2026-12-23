class Solution {
    public int missingInteger(int[] nums) {
        int sum = nums[0];
        for (int i = 1; i < nums.length && nums[i] == nums[i - 1] + 1; i++) {
            sum += nums[i];
        }
        boolean[] present = new boolean[51];
        for (int x : nums) present[x] = true;
        while (sum < present.length && present[sum]) sum++;
        return sum;
    }
}
