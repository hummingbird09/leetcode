class Solution {
    public int countPrefixes(String[] words, String s) {
        ArrayList<String> list = new ArrayList<>();
        String push = "";
        for(int i = 0 ; i<s.length() ; i++){
            push +=s.charAt(i);
            list.add(push);
        }
        int count = 0;
        for(int i = 0; i<words.length;i++){
            if(list.contains(words[i])){

                count++;
            }
        }
        return count;
    }
}