class Solution {
    public int[] lexicographicallySmallestArray(int[] nums, int limit) {
        int n = nums.length;
        Integer[] order = new Integer[n];
        for (int i = 0; i < n; i++) {
            order[i] = i;
        }
        Arrays.sort(order, (a, b) -> Integer.compare(nums[a], nums[b]));
        int[] result = new int[n];
        int start = 0;
        while (start < n) {
            int end = start + 1;
            while (end < n && nums[order[end]] - nums[order[end - 1]] <= limit) {
                end++;
            }
            Integer[] positions = Arrays.copyOfRange(order, start, end);
            Arrays.sort(positions);
            for (int i = 0; i < positions.length; i++) {
                result[positions[i]] = nums[order[start + i]];
            }
            start = end;
        }
        return result;
    }
}
