class Solution {
    private char[] a;
    private char[] b;
    private boolean[][][] vis;
    public boolean possiblyEquals(String s1, String s2) {
        a = s1.toCharArray();
        b = s2.toCharArray();
        vis = new boolean[a.length + 1][b.length + 1][2000];
        return dfs(0, 0, 0);
    }
    private boolean dfs(int i, int j, int diff) {
        if (i == a.length && j == b.length) {
            return diff == 0;
        }
        if (vis[i][j][diff + 1000]) {
            return false;
        }
        vis[i][j][diff + 1000] = true;
        if (i < a.length && Character.isDigit(a[i])) {
            int num = 0;
            for (int p = i; p < a.length && Character.isDigit(a[p]); p++) {
                num = num * 10 + (a[p] - '0');
                if (dfs(p + 1, j, diff + num)) {
                    return true;
                }
            }
            return false;
        }
        if (j < b.length && Character.isDigit(b[j])) {
            int num = 0;
            for (int q = j; q < b.length && Character.isDigit(b[q]); q++) {
                num = num * 10 + (b[q] - '0');
                if (dfs(i, q + 1, diff - num)) {
                    return true;
                }
            }
            return false;
        }
        if (diff == 0) {
            if (i < a.length && j < b.length && a[i] == b[j]) {
                return dfs(i + 1, j + 1, 0);
            }
            return false;
        }
        if (diff > 0) {
            return j < b.length && dfs(i, j + 1, diff - 1);
        }
        return i < a.length && dfs(i + 1, j, diff + 1);
    }
}
