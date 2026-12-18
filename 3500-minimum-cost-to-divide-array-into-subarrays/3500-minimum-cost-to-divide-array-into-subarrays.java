import java.util.Arrays;

class Solution {
    public long minimumCost(int[] nums, int[] cost, int k) {
        int n = nums.length;

        long[] prefNums = new long[n + 1];
        long[] prefCost = new long[n + 1];

        for (int i = 0; i < n; i++) {
            prefNums[i + 1] = prefNums[i] + nums[i];
            prefCost[i + 1] = prefCost[i] + cost[i];
        }

        long[] dp = new long[n + 1];
        Arrays.fill(dp, Long.MAX_VALUE / 4);
        dp[0] = 0;

        for (int end = 1; end <= n; end++) {
            for (int start = 0; start < end; start++) {
                long base = prefNums[end] * (prefCost[end] - prefCost[start]);

                long cutExtra = 0;
                if (start > 0) {
                    cutExtra = (long) k * (prefCost[n] - prefCost[start]);
                }

                long candidate = dp[start] + base + cutExtra;
                dp[end] = Math.min(dp[end], candidate);
            }
        }

        return dp[n] + (long) k * prefCost[n];
    }
}