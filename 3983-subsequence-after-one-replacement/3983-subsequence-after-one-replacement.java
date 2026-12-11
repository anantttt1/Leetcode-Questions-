class Solution {
    public boolean canMakeSubsequence(String s, String t) {
        int n = s.length(), m = t.length();
        if (n > m) return false;
        if (n == 1) return true;
        int[] pref = new int[n];
        int[] suff = new int[n];
        Arrays.fill(pref, -1);
        Arrays.fill(suff, -1);
        int i = 0, j = 0;
        while (i < n && j < m) {
            if (s.charAt(i) == t.charAt(j)) {
                pref[i] = j;
                i++;
            }
            j++;
        }
        if (pref[n - 1] != -1) return true;
        i = n - 1;
        j = m - 1;
        while (i >= 0 && j >= 0) {
            if (s.charAt(i) == t.charAt(j)) {
                suff[i] = j;
                i--;
            }
            j--;
        }
        if ((suff[1] != -1 && suff[1] > 0) || (pref[n - 2] != -1 && pref[n - 2] < m - 1)) {
            return true;
        }
        for (int k = 1; k < n - 1; k++) {
            if (pref[k - 1] != -1 && suff[k + 1] != -1 && pref[k - 1] < suff[k + 1] - 1) {
                return true;
            }
        }
        return false;
    }
}
