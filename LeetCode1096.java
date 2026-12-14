import java.util.*;

class Solution {
    private String s;
    private int pos;

    public List<String> braceExpansionII(String expression) {
        s = expression;
        pos = 0;
        return new ArrayList<>(new TreeSet<>(union()));
    }

    private Set<String> union() {
        Set<String> result = new HashSet<>(concat());
        while (pos < s.length() && s.charAt(pos) == ',') {
            pos++;
            result.addAll(concat());
        }
        return result;
    }

    private Set<String> concat() {
        Set<String> result = new HashSet<>();
        result.add("");
        while (pos < s.length() && s.charAt(pos) != ',' && s.charAt(pos) != '}') {
            Set<String> part;
            if (s.charAt(pos) == '{') {
                pos++;
                part = union();
                pos++;
            } else {
                part = Set.of(String.valueOf(s.charAt(pos++)));
            }
            Set<String> next = new HashSet<>();
            for (String a : result) for (String b : part) next.add(a + b);
            result = next;
        }
        return result;
    }
}
