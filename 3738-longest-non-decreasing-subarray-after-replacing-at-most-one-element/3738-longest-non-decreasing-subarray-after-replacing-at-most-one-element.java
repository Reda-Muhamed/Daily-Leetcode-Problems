class Solution {
    public int longestSubarray(int[] nums) {
        int len = nums.length;

        int[] pref = new int[len];
        int[] suff = new int[len];

        pref[0] = 1;
        suff[len - 1] = 1;
        int j = len - 2;

        for (int i = 1; i < len; i++, j--) {
            if (nums[i] >= nums[i - 1]) {
                pref[i] = pref[i - 1] + 1;
            } else {
                pref[i] = 1;
            }
            if (nums[j] <= nums[j + 1]) {
                suff[j] = suff[j + 1] + 1;
            } else {
                suff[j] = 1;
            }
        }
        int ans = 0;
        for (int i = 0; i < len; i++) {
            int left = i == 0 ? 0 : pref[i - 1];
            int right = i == len - 1 ? 0 : suff[i + 1];
            if (left == 0 || right == 0 || nums[i - 1] <= nums[i + 1]) {
                ans = Math.max(ans, left + right + 1);
            } else {
                ans = Math.max(ans, (Math.max(left, right) + 1));
            }
        }
        return ans;
    }
}