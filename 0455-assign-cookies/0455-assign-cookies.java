import java.util.Arrays;

class Solution {
    public int findContentChildren(int[] g, int[] s) {
        try {
            Thread thread1 = new Thread(() -> Arrays.sort(g));
            Thread thread2 = new Thread(() -> Arrays.sort(s));
            thread1.start();
            thread2.start();
            thread1.join();
            thread2.join();
        } catch (Exception e) {
        }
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