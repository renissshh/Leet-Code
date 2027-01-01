class Solution {
    public String lexGreaterPermutation(String s, String target) {
        int[] count = new int[26];
        for (char c : s.toCharArray()) count[c - 'a']++;

        String best = "";

        for (int i = 0; i < s.length(); i++) {
            int t = target.charAt(i) - 'a';

            // go bigger here
            for (int c = t + 1; c < 26; c++) {
                if (count[c] > 0) {
                    count[c]--;
                    best = target.substring(0, i) + (char) ('a' + c) + sortedRest(count);
                    count[c]++;      // put it back
                    break;
                }
            }

            // keep matching
            if (count[t] == 0) break;
            count[t]--;
        }
        return best;
    }

    private String sortedRest(int[] count) {
        StringBuilder sb = new StringBuilder();
        for (int c = 0; c < 26; c++)
            for (int k = 0; k < count[c]; k++) sb.append((char) ('a' + c));
        return sb.toString();
    }
}
