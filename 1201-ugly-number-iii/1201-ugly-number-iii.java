class Solution {
    public int nthUglyNumber(int n, int a, int b, int c) {
       
        int left = 1;
        int right = Integer.MAX_VALUE;
        while (left < right) {
            int mid = left + (right - left) / 2;
            if(countUglyBeforeN(mid, a, b, c) < n) {
                left = mid + 1;
            } else {
                right = mid;
            }
        }
        return left;
    }

    private static long gcd(long x, long y) {
        if (y==0) return x;
        return gcd(y, x%y);
    }

    private static long lcm(long x, long y) {
        return Math.abs(x*y)/gcd(x,y);
    }

    private static int countUglyBeforeN(int n, int a, int b, int c) {
        return (int) (n/a + n/b + n/c + n/lcm(a,lcm(b,c)) - n/lcm(a,b) - n/lcm(a,c) - n/lcm(b,c));
    }
}