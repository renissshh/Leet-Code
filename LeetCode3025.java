import java.util.*;

class Solution {
    public int numberOfPairs(int[][] points) {
        Arrays.sort(points, (a, b) -> a[0] != b[0] ? a[0] - b[0] : b[1] - a[1]);
        int n = points.length, count = 0;
        for (int i = 0; i < n; i++) {
            int top = points[i][1];
            int best = Integer.MIN_VALUE;
            for (int j = i + 1; j < n; j++) {
                int y = points[j][1];
                if (y <= top && y > best) {
                    count++;
                    best = y;
                }
            }
        }
        return count;
    }
}
