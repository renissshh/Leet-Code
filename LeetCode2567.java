import java.util.*;

class Solution {
    public int minimizeSum(int[] nums) {
        Arrays.sort(nums);
        int n = nums.length;
        int dropBothSmall = nums[n - 1] - nums[2];
        int dropBothLarge = nums[n - 3] - nums[0];
        int dropOneEach = nums[n - 2] - nums[1];
        return Math.min(dropOneEach, Math.min(dropBothSmall, dropBothLarge));
    }
}
