class Solution {
    public boolean canMakeSubsequence(String s, String t) {
         int n = s.length();
        int m = t.length();
        if (n > m) {
            return false;
        }

        int a = 0; // Longest prefix of s matched with 0 replacements
        int b = 0; // Longest prefix of s matched with at most 1 replacement

        for (int i = 0; i < m; i++) {
            char ch = t.charAt(i);

            int nextB = (b < n && ch == s.charAt(b)) ? b + 1 : b;
       
            b = Math.max(nextB, a + 1);
            if (a < n && ch == s.charAt(a)) {
                a++;
            }
        }

        return b >= n;
    }
}