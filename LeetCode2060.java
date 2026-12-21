class Solution {
    private String a, b;
    private Boolean[][][] memo;
    private static final int OFFSET = 1000;

    public boolean possiblyEquals(String s1, String s2) {
        a = s1;
        b = s2;
        memo = new Boolean[a.length() + 1][b.length() + 1][2 * OFFSET + 1];
        return go(0, 0, 0);
    }

    private boolean go(int i, int j, int diff) {
        if (i == a.length() && j == b.length()) return diff == 0;
        if (memo[i][j][diff + OFFSET] != null) return memo[i][j][diff + OFFSET];
        boolean ok = false;
        if (i < a.length() && Character.isDigit(a.charAt(i))) {
            int val = 0;
            for (int k = i; k < a.length() && Character.isDigit(a.charAt(k)) && !ok; k++) {
                val = val * 10 + (a.charAt(k) - '0');
                ok = go(k + 1, j, diff + val);
            }
        } else if (j < b.length() && Character.isDigit(b.charAt(j))) {
            int val = 0;
            for (int k = j; k < b.length() && Character.isDigit(b.charAt(k)) && !ok; k++) {
                val = val * 10 + (b.charAt(k) - '0');
                ok = go(i, k + 1, diff - val);
            }
        } else if (diff > 0) {
            ok = j < b.length() && go(i, j + 1, diff - 1);
        } else if (diff < 0) {
            ok = i < a.length() && go(i + 1, j, diff + 1);
        } else {
            ok = i < a.length() && j < b.length() && a.charAt(i) == b.charAt(j) && go(i + 1, j + 1, 0);
        }
        memo[i][j][diff + OFFSET] = ok;
        return ok;
    }
}
