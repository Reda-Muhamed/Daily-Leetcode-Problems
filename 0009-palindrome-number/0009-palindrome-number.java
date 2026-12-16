class Solution {
    public boolean isPalindrome(int x) {
        if (x < 0)
            return false;
        int original = x;
        int reverse = 0;
        int t = 0;
        while (original > 0) {
            t = original % 10;
            reverse = reverse * 10 + t;
            original /= 10;
        }

        return x == reverse ? true : false;
    }
}