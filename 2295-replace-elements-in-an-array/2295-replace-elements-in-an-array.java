import java.util.HashMap;
import java.util.Map;

class Solution {
    public int[] arrayChange(int[] nums, int[][] operations) {
        int len = nums.length;
        Map<Integer, Integer> mp = new HashMap<>();
        for (int i = 0; i < len; i++) {
            mp.put(nums[i], i);
        }

        for(int[] t : operations){
            Integer el = mp.get(t[0]);
            if(el!=null){
                nums[el] = t[1];
                mp.remove(t[0]);
                mp.put(t[1], el);
            }
        }
        return nums;
    }
}