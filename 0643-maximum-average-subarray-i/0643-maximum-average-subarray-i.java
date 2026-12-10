class Solution {
    public double findMaxAverage(int[] nums, int k) {

        long sumOfK = 0;

        for (int i = 0; i < k; i++) {
            sumOfK += nums[i];
        }
        int len = nums.length;
        long ans = sumOfK;
        for (int i = 1; i <= len - k; i++) {
            sumOfK-=nums[i-1];
            sumOfK+=nums[i+k-1];
            ans = Math.max(ans, sumOfK);
        }
        return (double)ans/k;

    }
}