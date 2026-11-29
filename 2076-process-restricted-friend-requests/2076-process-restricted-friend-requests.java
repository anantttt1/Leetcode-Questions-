class Solution {
    private int[] parent;
    public boolean[] friendRequests(int n, int[][] restrictions, int[][] requests) {
        parent = new int[n];
        for (int i = 0; i < n; i++) {
            parent[i] = i;
        }
        boolean[] ans = new boolean[requests.length];
        for (int i = 0; i < requests.length; i++) {
            int u = find(requests[i][0]);
            int v = find(requests[i][1]);
            if (u == v) {
                ans[i] = true;
                continue;
            }
            boolean valid = true;
            for (int[] res : restrictions) {
                int x = find(res[0]);
                int y = find(res[1]);
                if ((u == x && v == y) || (u == y && v == x)) {
                    valid = false;
                    break;
                }
            }
            if (valid) {
                parent[u] = v;
                ans[i] = true;
            }
        }
        return ans;
    }
    private int find(int x) {
        if (parent[x] != x) {
            parent[x] = find(parent[x]);
        }
        return parent[x];
    }
}
