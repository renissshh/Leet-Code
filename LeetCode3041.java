class Solution {
    public int maxSelectedElements(int[] nums) {
        Arrays.sort(nums);
        Map<Integer, Integer> dp = new HashMap<>();
        int best = 0;
        for (int num : nums) {
            int increased = dp.getOrDefault(num, 0) + 1;
            int unchanged = dp.getOrDefault(num - 1, 0) + 1;
            dp.put(num + 1, increased);
            dp.put(num, unchanged);
            best = Math.max(best, Math.max(increased, unchanged));
        }
        return best;
    }
}
