class Solution {
    public int firstMatchingIndex(String s) {
        int len = s.length();
        char[] str = new char[len];
        str = s.toCharArray();
        for (int i = 0;i<len;i++) {
            if(str[i]==str[len-i-1]) {
                return i;
            }
        }
        return -1;
    }
}