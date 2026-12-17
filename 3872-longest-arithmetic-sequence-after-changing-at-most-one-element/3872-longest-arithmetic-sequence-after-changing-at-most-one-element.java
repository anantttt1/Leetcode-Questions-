class Solution {
    public int longestArithmetic(int[] a) {
        int len = a.length, res = 3;
        int[] p = new int[len], s = new int[len];
        Arrays.fill(p, 2);
        Arrays.fill(s, 2);
        p[0] = s[len - 1] = 1;
        for (int idx = 2; idx < len; idx++) if (a[idx] - a[idx - 1] == a[idx - 1] - a[idx - 2]) p[idx] = p[idx - 1] + 1;
        for (int idx = len - 3; idx >= 0; idx--) if (a[idx + 1] - a[idx] == a[idx + 2] - a[idx + 1]) s[idx] = s[idx + 1] + 1;
        res = Math.max(res, Math.max(s[1] + 1, p[len - 2] + 1));
        for (int idx = 1; idx < len - 1; idx++) {
            res = Math.max(res, Math.max(p[idx - 1] + 1, s[idx + 1] + 1));
            int gap = a[idx + 1] - a[idx - 1];
            if (gap % 2 == 0) {
                int step = gap / 2, cur = 3;
                if (idx > 1 && a[idx - 1] - a[idx - 2] == step) cur += p[idx - 1] - 1;
                if (idx < len - 2 && a[idx + 2] - a[idx + 1] == step) cur += s[idx + 1] - 1;
                res = Math.max(res, cur);
            }
        }
        return res;
    }
}
