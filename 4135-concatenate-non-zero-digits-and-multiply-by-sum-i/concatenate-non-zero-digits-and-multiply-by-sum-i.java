
class Solution {
    public long sumAndMultiply(int n) {
        long x = 0;
        long sum = 0;

        while (n > 0) {
            int digit = n % 10;

            if (digit != 0) {
                x = x * 10 + digit;
                sum += digit;
            }

            n /= 10;
        }

        // Reverse x to restore original digit order
        long result = 0;

        while (x > 0) {
            result = result * 10 + x % 10;
            x /= 10;
        }

        return result * sum;
    }
}
