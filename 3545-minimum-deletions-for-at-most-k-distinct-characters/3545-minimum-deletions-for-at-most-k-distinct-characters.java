import java.util.Arrays;

class Solution {
    public int minDeletion(String s, int k) {
        int len = s.length();
        int uniq = 0;
        if (len <= k)
            return 0;
        int[] arr = new int[26];
        for (char c : s.toCharArray()) {
            if (arr[c - 'a'] == 0)
                uniq++;
            arr[c - 'a']++;
        }
        if (uniq <= k)
            return 0;
        Arrays.sort(arr);
        int res = 0;
        for (int i = 0; i < 26; i++) {
            if (arr[i] == 0)
                continue;
            if (uniq > k) {
                res+=arr[i];
                uniq--;
            }
        }
        return  res;
    }

}