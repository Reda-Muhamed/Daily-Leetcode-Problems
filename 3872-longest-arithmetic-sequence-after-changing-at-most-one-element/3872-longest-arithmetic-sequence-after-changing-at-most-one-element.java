class Solution {
    public int longestArithmetic(int[] nums) {

        int len = nums.length;

        // preff array to get the longest subsequense tha ending at i
        int[] pref = new int[len];
        int currentLen = 0;
        int prevLength = 0;
        pref[0] = 1;
        pref[1] = 2;

        for (int i = 2; i < len; i++) {
            currentLen = nums[i - 1] - nums[i];
            prevLength = nums[i - 2] - nums[i - 1];
            if (currentLen == prevLength) {
                pref[i] = pref[i - 1] + 1;
            } else {
                pref[i] = 2;
            }
        }

        // suff array to get the longest subsequense that starting at i
        int[] suff = new int[len];
        suff[len - 1] = 1;
        suff[len - 2] = 2;
        for (int i = len - 3; i >= 0; i--) {
            currentLen = nums[i] - nums[i + 1];
            prevLength = nums[i + 1] - nums[i + 2];
            if (currentLen == prevLength) {
                suff[i] = suff[i + 1] + 1;
            } else {
                suff[i] = 2;
            }
        }

        // get the max subseq
        int res = 0;
        for (int i = 0; i < len; i++) {
            int left = i == 0 ? 0 : pref[i - 1];
            int right = i == len - 1 ? 0 : suff[i + 1];
            res = Math.max(res, left + 1);
            res = Math.max(res, right + 1);
            if (i > 0 && i < len - 1 && (nums[i + 1] - nums[i - 1]) % 2 == 0) {
                int d = (nums[i + 1] - nums[i - 1]) / 2;
                int leftPart = 1;
                if (i >= 2 && nums[i - 1] - nums[i - 2] == d) {
                    leftPart = pref[i - 1];
                }
                int rightPart = 1;
                if (i <= len - 3 && nums[i + 2] - nums[i + 1] == d) {
                    rightPart = suff[i + 1];
                }
                res = Math.max(res, leftPart + rightPart + 1);

            }
        }
        return res;

    }
}