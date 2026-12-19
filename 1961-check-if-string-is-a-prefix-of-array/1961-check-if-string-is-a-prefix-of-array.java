class Solution {
    public boolean isPrefixString(String s, String[] words) {
        int n = s.length();
        int i = 0;
        for (String w : words) {
            int m = w.length();
            if (i + m > n || !s.startsWith(w, i)) {
                return false;
            }
            i += m;
            if (i == n) {
                return true;
            }
        }
        return false;
    }
}