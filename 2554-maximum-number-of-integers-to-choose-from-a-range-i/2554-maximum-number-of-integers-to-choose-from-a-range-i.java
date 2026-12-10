import java.util.HashSet;
import java.util.Set;

class Solution {
    public int maxCount(int[] banned, int n, int maxSum) {
        Set<Integer> set = new HashSet<>();
        for (int b : banned) {
            if (b >= 1 && b <= n) {
                set.add(b);
            }
        }

        long sum = 0;
        int count = 0;

        for (int i = 1; i <= n; i++) {
            if (!set.contains(i)) {
                if (sum + i > maxSum) {
                    break;
                }
                sum += i;
                count++;
            }
        }

        return count;
    }
}