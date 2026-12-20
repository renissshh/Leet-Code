class Solution {
    public int distinctSubseqII(String s) {
        final long MOD = 1_000_000_007L;
        long[] endsWith = new long[26];
        long total = 0;
        for (char ch : s.toCharArray()) {
            int c = ch - 'a';
            long added = (total + 1 - endsWith[c] + MOD) % MOD;
            endsWith[c] = (total + 1) % MOD;
            total = (total + added) % MOD;
        }
        return (int) total;
    }
}
