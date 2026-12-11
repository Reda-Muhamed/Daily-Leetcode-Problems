import java.util.HashMap;
import java.util.Map;

class Solution {
    public boolean containsDuplicate(int[] nums) {
        int len = nums.length;
        Map<Integer, Integer> mp = new HashMap<>();
        for (int i = 0; i < len; i++) {
            Integer x = mp.get(nums[i]);
            
            if(x==null)
                mp.put(nums[i], 1);
            else
                return true;
        }
        return false;
        
    }
}