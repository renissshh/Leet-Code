class Solution {
    public String smallestPalindrome(String s) {
        int[] count = new int[26];
        for (char c : s.toCharArray()) count[c - 'a']++;
        StringBuilder half = new StringBuilder();
        String middle = "";
        for (int c = 0; c < 26; c++) {
            for (int k = 0; k < count[c] / 2; k++) half.append((char) ('a' + c));
            if (count[c] % 2 == 1) middle = String.valueOf((char) ('a' + c));
        }
        String left = half.toString();
        return left + middle + half.reverse();
    }
}
