class Solution {
    public String resultingString(String s) {
        StringBuilder res = new StringBuilder();
        for (int i = 0; i < s.length(); i++) {
            char ch = s.charAt(i);
            int len = res.length();
            if (len > 0) {
                int d = Math.abs(res.charAt(len - 1) - ch);
                if (d == 1 || d == 25) {
                    res.setLength(len - 1);
                    continue;
                }
            }
            res.append(ch);
        }
        return res.toString();
    }
}