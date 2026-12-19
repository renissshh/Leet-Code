class Solution {
    public boolean isPrefixString(String s, String[] words) {
        int pos = 0;
        for (String w : words) {
            if (!s.startsWith(w, pos)) return false;
            pos += w.length();
            if (pos == s.length()) return true;
        }
        return false;
    }
}
