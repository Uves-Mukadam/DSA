class Solution {
    String s1, s2;
    Boolean[][][] dp;

    public boolean possiblyEquals(String s1, String s2) {
        this.s1 = s1;
        this.s2 = s2;

        dp = new Boolean[s1.length() + 1][s2.length() + 1][2001];

        return dfs(0, 0, 0);
    }

    boolean dfs(int i, int j, int diff) {
        if (i == s1.length() && j == s2.length()) {
            return diff == 0;
        }

        if (dp[i][j][diff + 1000] != null) {
            return dp[i][j][diff + 1000];
        }

        boolean res = false;
        int num = 0;

        for (int k = i; k < s1.length() && k < i + 3; k++) {
            if (Character.isDigit(s1.charAt(k))) {
                num = num * 10 + s1.charAt(k) - '0';
                res |= dfs(k + 1, j, diff + num);
            } else {
                break;
            }
        }

        num = 0;

        for (int k = j; k < s2.length() && k < j + 3; k++) {
            if (Character.isDigit(s2.charAt(k))) {
                num = num * 10 + s2.charAt(k) - '0';
                res |= dfs(i, k + 1, diff - num);
            } else {
                break;
            }
        }

        if (i < s1.length() && Character.isLetter(s1.charAt(i))) {
            if (diff < 0) {
                res |= dfs(i + 1, j, diff + 1);
            }
        }

        if (j < s2.length() && Character.isLetter(s2.charAt(j))) {
            if (diff > 0) {
                res |= dfs(i, j + 1, diff - 1);
            }
        }

        if (diff == 0 && i < s1.length() && j < s2.length()
                && s1.charAt(i) == s2.charAt(j)
                && Character.isLetter(s1.charAt(i))) {
            res |= dfs(i + 1, j + 1, 0);
        }

        return dp[i][j][diff + 1000] = res;
    }
}