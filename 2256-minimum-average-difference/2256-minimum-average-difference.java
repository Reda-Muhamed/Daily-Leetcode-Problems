import java.util.Arrays;

class Solution {
    public int minimumAverageDifference(int[] nums) {
        int res = Integer.MAX_VALUE;
        int index = -1;
        int len = nums.length;
        long sumNext = Arrays.stream(nums).mapToLong(i -> i).sum();;
        int numberOfNextElements = len;
        int numberOfBeforeElements = 0;
        long sumBefore = 0L;

        // len = 2 ـــــــــــ i = 0 , 1

        for (int i = 0; i < len; i++) {
            sumBefore += nums[i];
            sumNext -= nums[i];
            numberOfBeforeElements++;
            numberOfNextElements--;
            if (numberOfNextElements != 0) {
                if (res > Math.abs((sumBefore / numberOfBeforeElements) - (sumNext / numberOfNextElements))) {
                    res = (int) Math.abs((sumBefore / numberOfBeforeElements) - (sumNext / numberOfNextElements));
                    index = i;
                }
            } else if (res > (sumBefore / numberOfBeforeElements)) {
                res = (int) (sumBefore / numberOfBeforeElements);
                index = i;
            }
        }
        return index;
    }
}