import java.util.*;

class Solution {
    public int[] countServers(int n, int[][] logs, int x, int[] queries) {
        Arrays.sort(logs, (a, b) -> Integer.compare(a[1], b[1]));
        int q = queries.length;
        Integer[] order = new Integer[q];
        for (int i = 0; i < q; i++) order[i] = i;
        Arrays.sort(order, (a, b) -> Integer.compare(queries[a], queries[b]));
        int[] perServer = new int[n + 1];
        int active = 0, left = 0, right = 0;
        int[] ans = new int[q];
        for (int idx : order) {
            int end = queries[idx], start = end - x;
            while (right < logs.length && logs[right][1] <= end) {
                if (perServer[logs[right][0]]++ == 0) active++;
                right++;
            }
            while (left < right && logs[left][1] < start) {
                if (--perServer[logs[left][0]] == 0) active--;
                left++;
            }
            ans[idx] = n - active;
        }
        return ans;
    }
}
