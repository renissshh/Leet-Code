class Solution {
    public int maxActiveSectionsAfterTrade(String s) {
        int n = s.length(), ones = 0, best = 0, prevZeros = 0, i = 0;
        while (i < n) {
            int j = i;
            while (j < n && s.charAt(j) == s.charAt(i)) j++;
            int len = j - i;
            if (s.charAt(i) == '1') {
                ones += len;
            } else {
                if (prevZeros > 0) best = Math.max(best, prevZeros + len);
                prevZeros = len;
            }
            i = j;
        }
        return ones + best;
    }
}
