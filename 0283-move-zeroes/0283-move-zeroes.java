class Solution {
    public void moveZeroes(int[] nums) {

        int len = nums.length;
        int pos = 0;
        for (int el : nums) {
            if (el!=0){
                nums[pos++] = el;
            }
        }
        while(pos < len) {
            nums[pos++] = 0;
        }
    }
}