class Solution {
    private static final int[] DAYS = {31, 28, 31, 30, 31, 30, 31, 31, 30, 31, 30, 31};

    public int countDaysTogether(String arriveAlice, String leaveAlice, String arriveBob, String leaveBob) {
        int start = Math.max(dayOfYear(arriveAlice), dayOfYear(arriveBob));
        int end = Math.min(dayOfYear(leaveAlice), dayOfYear(leaveBob));
        return Math.max(0, end - start + 1);
    }

    private int dayOfYear(String date) {
        int month = Integer.parseInt(date.substring(0, 2));
        int day = Integer.parseInt(date.substring(3));
        for (int m = 0; m < month - 1; m++) day += DAYS[m];
        return day;
    }
}
