class Solution {
    public boolean canMakeSubsequence(String s, String t) {
        int m = s.length(), n = t.length();
        int[] pre = new int[m + 1];
        int[] suf = new int[m + 1];
        int j = 0;
        for (int i = 0; i < m; i++) {
            if (pre[i] > n) {
                pre[i + 1] = n + 1;
                continue;
            }
            while (j < n && t.charAt(j) != s.charAt(i)) j++;
            pre[i + 1] = j < n ? ++j : n + 1;
        }
        suf[m] = n;
        j = n - 1;
        for (int i = m - 1; i >= 0; i--) {
            if (suf[i + 1] < 0) {
                suf[i] = -1;
                continue;
            }
            while (j >= 0 && t.charAt(j) != s.charAt(i)) j--;
            suf[i] = j >= 0 ? j-- : -1;
        }
        for (int i = 0; i < m; i++) {
            if (pre[i] <= n && suf[i + 1] >= 0 && pre[i] < suf[i + 1]) return true;
        }
        return false;
    }
}
