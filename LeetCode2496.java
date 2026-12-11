class Solution {
    public int maximumValue(String[] strs) {
        int best = 0;
        for (String s : strs) {
            boolean digits = true;
            for (char c : s.toCharArray()) {
                if (!Character.isDigit(c)) {
                    digits = false;
                    break;
                }
            }
            best = Math.max(best, digits ? Integer.parseInt(s) : s.length());
        }
        return best;
    }
}
