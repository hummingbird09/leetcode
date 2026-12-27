class Solution {
    public int longestPalindrome(String s) {
        HashMap<Character, Integer> map = new HashMap<>();
        char[] arr = s.toCharArray();
        for (int i = 0; i < arr.length; i++) {
            map.put(arr[i], map.getOrDefault(arr[i], 0) + 1);
        }

        int count = 0;
        boolean containsOdd = false;

        for (int v : map.values()) {
            count += v - (v % 2);
            if (v % 2 != 0) {
                containsOdd = true;
            }
        }

        if (containsOdd) {
            count += 1;
        }
        return count;
    }
}