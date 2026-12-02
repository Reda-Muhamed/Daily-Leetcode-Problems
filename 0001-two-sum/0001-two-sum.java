import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

class Solution {
    public int[] twoSum(int[] nums, int target) {
        List<Integer> list = new ArrayList<>();
        list = Arrays.stream(nums).boxed().collect(Collectors.toList());
        for (int i = 0; i < nums.length; i++) {
            int complement = target - nums[i];
            if (list.contains(complement) && list.indexOf(complement) != i) {
                return new int[] {i, list.indexOf(complement)};
            }
        }
        return new int[] {-1, -1};
    }
    
}