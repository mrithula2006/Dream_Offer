
class Solution {
    int[][][] dp;

    public int removeBoxes(int[] boxes) {
        int n = boxes.length;
        dp = new int[n][n][n];
        return solve(boxes, 0, n - 1, 0);
    }

    private int solve(int[] boxes, int l, int r, int k) {
        if (l > r) {
            return 0;
        }

        if (dp[l][r][k] != 0) {
            return dp[l][r][k];
        }

        int originalR = r;
        int originalK = k;

        while (r > l && boxes[r] == boxes[r - 1]) {
            r--;
            k++;
        }

        int ans = (k + 1) * (k + 1)
                + solve(boxes, l, r - 1, 0);

        for (int i = l; i < r; i++) {
            if (boxes[i] == boxes[r]) {
                int score = solve(boxes, l, i, k + 1)
                          + solve(boxes, i + 1, r - 1, 0);

                ans = Math.max(ans, score);
            }
        }

        dp[l][originalR][originalK] = ans;

        return ans;
    }
}
