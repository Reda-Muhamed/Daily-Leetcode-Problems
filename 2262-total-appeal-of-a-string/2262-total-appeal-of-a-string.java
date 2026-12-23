import java.util.Arrays;

class Solution {
    public long appealSum(String s) {
        int len = s.length();
        char[] c = s.toCharArray();
        int[] last = new int[26];

        Arrays.fill(last, -1);
        long cur = 0;
        long ans = 0;
        for (int i = 0; i < len; i++) {
            cur += i - last[c[i] - 'a'];
            ans += cur;
            last[c[i] - 'a'] = i;
        }
        return ans;

    }
}