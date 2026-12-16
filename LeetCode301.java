import java.util.*;

class Solution {
    private Set<String> result;
    private String s;

    public List<String> removeInvalidParentheses(String s) {
        this.s = s;
        result = new HashSet<>();
        int extraOpen = 0, extraClose = 0;
        for (char c : s.toCharArray()) {
            if (c == '(') extraOpen++;
            else if (c == ')') {
                if (extraOpen > 0) extraOpen--;
                else extraClose++;
            }
        }
        dfs(0, 0, extraOpen, extraClose, new StringBuilder());
        return new ArrayList<>(result);
    }

    private void dfs(int i, int open, int remOpen, int remClose, StringBuilder sb) {
        if (i == s.length()) {
            if (open == 0 && remOpen == 0 && remClose == 0) result.add(sb.toString());
            return;
        }
        char c = s.charAt(i);
        int len = sb.length();
        if (c == '(' && remOpen > 0) dfs(i + 1, open, remOpen - 1, remClose, sb);
        if (c == ')' && remClose > 0) dfs(i + 1, open, remOpen, remClose - 1, sb);
        sb.append(c);
        if (c != '(' && c != ')') {
            dfs(i + 1, open, remOpen, remClose, sb);
        } else if (c == '(') {
            dfs(i + 1, open + 1, remOpen, remClose, sb);
        } else if (open > 0) {
            dfs(i + 1, open - 1, remOpen, remClose, sb);
        }
        sb.setLength(len);
    }
}
