class Solution {
    public int reverse(int x) {
        int rev = 0;

        while (x != 0) {
            int a = x % 10;
            int next = rev * 10 + a;

            if ((next - a) / 10 != rev) {
                return 0;
            }

            rev = next;
            x /= 10;
        }

        return rev;
    }
}
