class Solution {
    private Boolean[][][] memo;
    public boolean possiblyEquals(String s1, String s2) {
        int n = s1.length();
        int m = s2.length();
        memo = new Boolean[n + 1][m + 1][2001];
        return dfs(s1, s2, 0, 0, 0);
    }
    private boolean dfs(String s1, String s2, int i, int j, int diff) {
        int n = s1.length();
        int m = s2.length();

        // Base case: both strings reached the end
        if (i == n && j == m) {
            return diff == 0;
        }

        // Return cached result if state was already evaluated
        if (memo[i][j][diff + 1000] != null) {
            return memo[i][j][diff + 1000];
        }

        // Case 1: s1[i] is a digit -> parse up to 3 consecutive digits and add to diff
        if (i < n && Character.isDigit(s1.charAt(i))) {
            int num = 0;
            for (int k = i; k < n && Character.isDigit(s1.charAt(k)); k++) {
                num = num * 10 + (s1.charAt(k) - '0');
                if (dfs(s1, s2, k + 1, j, diff + num)) {
                    return memo[i][j][diff + 1000] = true;
                }
            }
        }
        // Case 2: s2[j] is a digit -> parse up to 3 consecutive digits and subtract from diff
        else if (j < m && Character.isDigit(s2.charAt(j))) {
            int num = 0;
            for (int k = j; k < m && Character.isDigit(s2.charAt(k)); k++) {
                num = num * 10 + (s2.charAt(k) - '0');
                if (dfs(s1, s2, i, k + 1, diff - num)) {
                    return memo[i][j][diff + 1000] = true;
                }
            }
        }
        // Case 3: Neither is a digit -> resolve diff or match literal characters
        else {
            if (diff > 0) {
                // s1 has extra wildcard characters; consume one literal character from s2
                if (j < m && dfs(s1, s2, i, j + 1, diff - 1)) {
                    return memo[i][j][diff + 1000] = true;
                }
            } else if (diff < 0) {
                // s2 has extra wildcard characters; consume one literal character from s1
                if (i < n && dfs(s1, s2, i + 1, j, diff + 1)) {
                    return memo[i][j][diff + 1000] = true;
                }
            } else {
                // diff == 0: both pointers are aligned, so characters must match
                if (i < n && j < m && s1.charAt(i) == s2.charAt(j)) {
                    if (dfs(s1, s2, i + 1, j + 1, 0)) {
                        return memo[i][j][diff + 1000] = true;
                    }
                }
            }
        }

        return memo[i][j][diff + 1000] = false;
    }
}