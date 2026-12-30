class Solution {
    public int minSumOfLengths(int[] arr, int target) {
        int n = arr.length;
        int none = n + 1;
        int[] best = new int[n + 1];
        best[0] = none;
        int result = none;
        int sum = 0;
        int left = 0;
        for (int right = 0; right < n; right++) {
            sum += arr[right];
            while (sum > target) {
                sum -= arr[left];
                left++;
            }
            best[right + 1] = best[right];
            if (sum == target) {
                int length = right - left + 1;
                result = Math.min(result, length + best[left]);
                best[right + 1] = Math.min(best[right + 1], length);
            }
        }
        return result == none ? -1 : result;
    }
}
