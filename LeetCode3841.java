class Solution {
    private int[] enter;
    private int[] size;
    private int[] parent;
    private int[] top;
    private int[] tree;

    public List<Boolean> palindromePath(int n, int[][] edges, String s, String[] queries) {
        buildTree(n, edges);
        int[] bit = new int[n];
        tree = new int[n + 2];
        for (int node = 0; node < n; node++) {
            bit[node] = 1 << (s.charAt(node) - 'a');
            tree[enter[node]] ^= bit[node];
            tree[enter[node] + size[node]] ^= bit[node];
        }
        for (int i = 1; i < tree.length; i++) {
            int next = i + (i & -i);
            if (next < tree.length) tree[next] ^= tree[i];
        }
        List<Boolean> answer = new ArrayList<>(queries.length);
        for (String query : queries) {
            boolean isUpdate = query.charAt(0) == 'u';
            int i = isUpdate ? 7 : 6;
            int u = 0;
            while (query.charAt(i) != ' ') u = u * 10 + query.charAt(i++) - '0';
            i++;
            if (isUpdate) {
                int newBit = 1 << (query.charAt(i) - 'a');
                int change = bit[u] ^ newBit;
                if (change != 0) {
                    flipFrom(enter[u], change);
                    flipFrom(enter[u] + size[u], change);
                    bit[u] = newBit;
                }
            } else {
                int v = 0;
                while (i < query.length()) v = v * 10 + query.charAt(i++) - '0';
                int mask = rootMask(u) ^ rootMask(v) ^ bit[lca(u, v)];
                answer.add((mask & (mask - 1)) == 0);
            }
        }
        return answer;
    }

    private void buildTree(int n, int[][] edges) {
        int[] start = new int[n + 1];
        for (int[] edge : edges) {
            start[edge[0]]++;
            start[edge[1]]++;
        }
        for (int i = 0; i < n; i++) start[i + 1] += start[i];
        int[] adjacent = new int[2 * (n - 1)];
        for (int[] edge : edges) {
            adjacent[--start[edge[0]]] = edge[1];
            adjacent[--start[edge[1]]] = edge[0];
        }
        parent = new int[n];
        size = new int[n];
        enter = new int[n];
        top = new int[n];
        parent[0] = -1;
        int[] order = new int[n];
        int count = 1;
        for (int i = 0; i < n; i++) {
            int node = order[i];
            for (int j = start[node]; j < start[node + 1]; j++) {
                int next = adjacent[j];
                if (next != parent[node]) {
                    parent[next] = node;
                    order[count++] = next;
                }
            }
        }
        int[] heavy = new int[n];
        for (int i = n - 1; i > 0; i--) {
            int node = order[i];
            int above = parent[node];
            size[node]++;
            size[above] += size[node];
            if (heavy[above] == 0 || size[node] > size[heavy[above]]) heavy[above] = node;
        }
        size[0]++;
        int[] free = new int[n];
        enter[0] = 1;
        free[0] = 2;
        for (int i = 1; i < n; i++) {
            int node = order[i];
            int above = parent[node];
            enter[node] = free[above];
            free[above] += size[node];
            free[node] = enter[node] + 1;
            top[node] = heavy[above] == node ? top[above] : node;
        }
    }

    private int lca(int u, int v) {
        while (top[u] != top[v]) {
            if (enter[top[u]] > enter[top[v]]) u = parent[top[u]];
            else v = parent[top[v]];
        }
        return enter[u] < enter[v] ? u : v;
    }

    private void flipFrom(int index, int mask) {
        for (int i = index; i < tree.length; i += i & -i) tree[i] ^= mask;
    }

    private int rootMask(int node) {
        int mask = 0;
        for (int i = enter[node]; i > 0; i -= i & -i) mask ^= tree[i];
        return mask;
    }
}
