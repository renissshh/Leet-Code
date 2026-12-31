class Solution {
    private int[] enter;
    private int[] size;
    private int[][] up;
    private int[] tree;

    public List<Boolean> palindromePath(int n, int[][] edges, String s, String[] queries) {
        buildTree(n, edges);
        tree = new int[n + 2];
        int[] bit = new int[n];
        for (int node = 0; node < n; node++) {
            bit[node] = 1 << (s.charAt(node) - 'a');
            flipSubtree(node, bit[node]);
        }
        List<Boolean> answer = new ArrayList<>();
        for (String query : queries) {
            String[] parts = query.split(" ");
            int u = Integer.parseInt(parts[1]);
            if (parts[0].equals("update")) {
                int newBit = 1 << (parts[2].charAt(0) - 'a');
                flipSubtree(u, bit[u] ^ newBit);
                bit[u] = newBit;
            } else {
                int v = Integer.parseInt(parts[2]);
                int mask = rootMask(u) ^ rootMask(v) ^ bit[lca(u, v)];
                answer.add((mask & (mask - 1)) == 0);
            }
        }
        return answer;
    }

    private void buildTree(int n, int[][] edges) {
        List<List<Integer>> graph = new ArrayList<>();
        for (int i = 0; i < n; i++) graph.add(new ArrayList<>());
        for (int[] edge : edges) {
            graph.get(edge[0]).add(edge[1]);
            graph.get(edge[1]).add(edge[0]);
        }
        enter = new int[n];
        size = new int[n];
        up = new int[17][n];
        int[] order = new int[n];
        int count = 0;
        Deque<Integer> stack = new ArrayDeque<>();
        stack.push(0);
        while (!stack.isEmpty()) {
            int node = stack.pop();
            order[count++] = node;
            enter[node] = count;
            for (int next : graph.get(node)) {
                if (next != up[0][node]) {
                    up[0][next] = node;
                    stack.push(next);
                }
            }
        }
        for (int i = n - 1; i >= 0; i--) {
            int node = order[i];
            size[node]++;
            if (node != 0) size[up[0][node]] += size[node];
        }
        for (int j = 1; j < up.length; j++) {
            for (int node = 0; node < n; node++) {
                up[j][node] = up[j - 1][up[j - 1][node]];
            }
        }
    }

    private boolean isAncestor(int a, int b) {
        return enter[a] <= enter[b] && enter[b] < enter[a] + size[a];
    }

    private int lca(int u, int v) {
        if (isAncestor(u, v)) return u;
        for (int j = up.length - 1; j >= 0; j--) {
            if (!isAncestor(up[j][u], v)) u = up[j][u];
        }
        return up[0][u];
    }

    private void flipSubtree(int node, int mask) {
        flipFrom(enter[node], mask);
        flipFrom(enter[node] + size[node], mask);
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
