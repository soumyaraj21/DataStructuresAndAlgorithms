class Solution {
    public int longestArithmetic(int[] a) {
        int m = a.length;
        if (m <= 3) return m;
        int[] p = new int[m], s = new int[m];
        p[0] = 1; p[1] = 2;
        for (int k = 2; k < m; k++)
            p[k] = (a[k] - a[k - 1] == a[k - 1] - a[k - 2]) ? p[k - 1] + 1 : 2;
        s[m - 1] = 1; s[m - 2] = 2;
        for (int k = m - 3; k >= 0; k--)
            s[k] = (a[k + 1] - a[k] == a[k + 2] - a[k + 1]) ? s[k + 1] + 1 : 2;
        int res = Math.max(s[1] + 1, p[m - 2] + 1);
        for (int k = 1; k < m - 1; k++) {
            res = Math.max(res, Math.max(p[k - 1], s[k + 1]) + 1);
            long gap = (long) a[k + 1] - a[k - 1];
            if ((gap & 1L) == 0L) {
                long step = gap >> 1;
                int span = 3;
                if (k >= 2 && (long) a[k - 1] - a[k - 2] == step) span += p[k - 1] - 1;
                if (k <= m - 3 && (long) a[k + 2] - a[k + 1] == step) span += s[k + 1] - 1;
                res = Math.max(res, span);
            }
        }
        return res;
    }
}