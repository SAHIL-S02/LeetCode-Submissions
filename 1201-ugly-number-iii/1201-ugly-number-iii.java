class Solution {

    static final long LIMIT = 2000000000L;

    long gcd(long a, long b) {
        return b == 0 ? a : gcd(b, a % b);
    }

    long lcm(long a, long b) {
        if (a > LIMIT || b > LIMIT) {
            return LIMIT + 1;
        }

        long g = gcd(a, b);

        if (a / g > LIMIT / b) {
            return LIMIT + 1;
        }

        return (a / g) * b;
    }

    public int nthUglyNumber(int n, int a, int b, int c) {

        long ab = lcm(a, b);
        long ac = lcm(a, c);
        long bc = lcm(b, c);

        long abc = lcm(ab, c);

        long low = 1;
        long high = LIMIT;

        while (low < high) {

            long mid = low + (high - low) / 2;

            long count = mid / a
                       + mid / b
                       + mid / c
                       - mid / ab
                       - mid / ac
                       - mid / bc
                       + mid / abc;

            if (count >= n) {
                high = mid;
            } else {
                low = mid + 1;
            }
        }

        return (int) low;
    }
}