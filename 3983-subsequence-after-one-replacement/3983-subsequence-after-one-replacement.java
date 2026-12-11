class Solution {
    public boolean canMakeSubsequence(String s, String t) {
        int n = s.length(), m = t.length();
        if (n > m) return false;

        int[] pref = new int[n + 1];
        pref[0] = 0;
        for (int i = 0; i < n; i++) {
            if (pref[i] == -1) {
                pref[i + 1] = -1;
            } else {
                int j = pref[i];
                while (j < m && t.charAt(j) != s.charAt(i)) j++;
                pref[i + 1] = (j < m ? j + 1 : -1);
            }
        }

        int[] suff = new int[n + 1];
        suff[n] = m;
        for (int i = n - 1; i >= 0; i--) {
            if (suff[i + 1] == -1) {
                suff[i] = -1;
            } else {
                int j = suff[i + 1] - 1;
                while (j >= 0 && t.charAt(j) != s.charAt(i)) j--;
                suff[i] = j;
            }
        }

        for (int i = 0; i < n; i++) {
            if (pref[i] != -1 && suff[i + 1] != -1 && pref[i] < suff[i + 1]) {
                return true;
            }
        }
        return false;
    }
}