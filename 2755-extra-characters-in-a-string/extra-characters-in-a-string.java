
class Solution {

    HashSet<String> set = new HashSet<>();
    int[] dp;

    public int backtrack(String s) {

        int n = s.length();

        if (n == 0) return 0;

        if (dp[n] != -1) return dp[n];

        int min = 1 + backtrack(s.substring(1));

        for (int j = 1; j <= n; j++) {

            String sub = s.substring(0, j);

            if (set.contains(sub)) {

                int ans = backtrack(s.substring(j));

                min = Math.min(min, ans);
            }
        }

        return dp[n] = min;
    }

    public int minExtraChar(String s, String[] dict) {

        for (String str : dict) {
            set.add(str);
        }

        dp = new int[s.length() + 1];
        Arrays.fill(dp, -1);

        return backtrack(s);
    }
}
