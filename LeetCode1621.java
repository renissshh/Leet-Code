class Solution {
    public int numberOfSets(int n, int k) {
        int mod = 1_000_000_007;
        int total = n + k - 1;
        int choose = 2 * k;
        int[] comb = new int[choose + 1];
        comb[0] = 1;
        for (int i = 1; i <= total; i++) {
            for (int j = Math.min(i, choose); j >= 1; j--) {
                comb[j] = (comb[j] + comb[j - 1]) % mod;
            }
        }
        return comb[choose];
    }
}
