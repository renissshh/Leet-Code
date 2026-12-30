class Solution {
    public boolean sumGame(String num) {
        int n = num.length();
        int balance = 0;
        for (int i = 0; i < n; i++) {
            char c = num.charAt(i);
            int value = c == '?' ? 9 : 2 * (c - '0');
            balance += i < n / 2 ? value : -value;
        }
        return balance != 0;
    }
}
