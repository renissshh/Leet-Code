class Solution {
    public int maxPalindromes(String s, int k) {
        int count = 0;
        int start = 0;
        for (int end = k - 1; end < s.length(); end++) {
            if (isPalindrome(s, end - k + 1, end, start) || isPalindrome(s, end - k, end, start)) {
                count++;
                start = end + 1;
            }
        }
        return count;
    }

    private boolean isPalindrome(String s, int left, int right, int start) {
        if (left < start) return false;
        while (left < right) {
            if (s.charAt(left++) != s.charAt(right--)) return false;
        }
        return true;
    }
}
