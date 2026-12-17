class Solution {
    public int maxProfit(int[] prices) {
        int len = prices.length;
        int[] maxFromLeft = new int[len];
        maxFromLeft[len - 1] = prices[len - 1];
        for (int i = len - 2; i >= 0; i--) {
            maxFromLeft[i] = prices[i] > maxFromLeft[i + 1] ? prices[i] : maxFromLeft[i + 1];
        }
        int res = 0;
        for (int i = 0; i < len; i++) {
            res = Math.max(res, maxFromLeft[i] - prices[i]);
        }
        return res;
    }
}