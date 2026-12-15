class Solution {
    public char findTheDifference(String s, String t) {
        char[] sArr = s.toCharArray();
        char[] tArr = t.toCharArray();
        TreeMap<Character, Integer> sMap = new TreeMap<>();
        TreeMap<Character, Integer> tMap = new TreeMap<>();

        for (int i = 0; i < sArr.length; i++) {
            sMap.put(sArr[i], sMap.getOrDefault(sArr[i], 0) + 1);
        }

        for (int i = 0; i < tArr.length; i++) {
            tMap.put(tArr[i], tMap.getOrDefault(tArr[i], 0) + 1);
        }

        char val = ' ';
        for (Map.Entry<Character, Integer> e : tMap.entrySet()) {
            int sCount = sMap.getOrDefault(e.getKey(), 0);
            if (e.getValue() != sCount) {
                val = e.getKey();
                break;
            }
        }
        return val;
    }
}