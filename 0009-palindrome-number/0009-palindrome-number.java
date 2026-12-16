class Solution {
    public boolean isPalindrome(int x) {
        if (x<0)
            return false;
        String s = Integer.toString(x);
        int len = s.length();
        int t = len-1;
        for(int i = 0; i<len/2;i++){
            if(s.charAt(i) != s.charAt(t--))
                return false;
        }
        return true;
    }
}