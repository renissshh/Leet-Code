class Solution {
    public long countCommas(long n) {
        long total = 0;
        long start = 1;
        while (n / start >= 1000) {
            start *= 1000;
            total += n - start + 1;
        }
        return total;
    }
}
