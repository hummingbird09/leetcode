class Solution {
    private static final long MOD = 1_000_000_007L;

    public int countValidStrings(int n, int k) {
        long firstPart = modPow(26, k, MOD);
        long secondPart = modPow(25, n - k, MOD);
        long ans = (firstPart * secondPart) % MOD;
        return (int) ans;
    }

    private long modPow(long base, long exp, long mod) {
        long result = 1L;
        base %= mod;
        while (exp > 0) {
            if ((exp & 1L) == 1L) {
                result = (result * base) % mod;
            }
            base = (base * base) % mod;
            exp >>= 1;
        }
        return result;
    }
}