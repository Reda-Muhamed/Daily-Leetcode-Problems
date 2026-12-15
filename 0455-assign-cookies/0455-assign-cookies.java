import java.util.Arrays;

class Solution {
    public int findContentChildren(int[] g, int[] s) {
        Arrays.sort(g);
        Arrays.sort(s);
        int res = 0;
        int i = g.length -1 ;
        for (int j = s.length - 1; j >= 0; j--) {
            while(i>=0) {
                if(s[j]>=g[i]) {
                    res++;
                    i--;
                    break;
                }
                i--;
            }
        }
        return res;

    }
}