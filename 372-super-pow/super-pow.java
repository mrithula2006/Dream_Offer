
class Solution {
    public int superPow(int a, int[] b) {
        return calculate(a, b, b.length);
    }

    public int calculate(int a, int[] b, int n) {

        if (n == 0) {
            return 1;
        }

        int last = b[n - 1];

        int part1 = pow(calculate(a, b, n - 1), 10);
        int part2 = pow(a, last);

        return (part1 * part2) % 1337;
    }

    public int pow(int a, int n) {

        int result = 1;
        a %= 1337;

        while (n > 0) {
            result = (result * a) % 1337;
            n--;
        }

        return result;
    }
}
