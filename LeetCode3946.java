import java.util.*;

class Solution {
    public int maximumSaleItems(int[][] items, int budget) {
        int n = items.length;
        int minPrice = Integer.MAX_VALUE;
        int[] gain = new int[n];
        for (int i = 0; i < n; i++) {
            minPrice = Math.min(minPrice, items[i][1]);
            for (int j = 0; j < n; j++) {
                if (j != i && items[j][0] % items[i][0] == 0) gain[i]++;
            }
            gain[i]++;
        }
        int[] dp = new int[budget + 1];
        Arrays.fill(dp, -1);
        dp[0] = 0;
        for (int i = 0; i < n; i++) {
            int p = items[i][1];
            for (int w = budget; w >= p; w--) {
                if (dp[w - p] >= 0) dp[w] = Math.max(dp[w], dp[w - p] + gain[i]);
            }
        }
        int best = 0;
        for (int w = 0; w <= budget; w++) {
            if (dp[w] >= 0) best = Math.max(best, dp[w] + (budget - w) / minPrice);
        }
        return best;
    }
}
