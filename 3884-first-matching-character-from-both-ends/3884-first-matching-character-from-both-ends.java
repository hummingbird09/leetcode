class Solution {
    public int firstMatchingIndex(String s) {
        if(s.length() == 1){
            return 0;
        }
        int i = 0;
        int j = s.length()-1;
        char[] arr = s.toCharArray();
        while(i<j){
            if(arr[i] == arr[j-i]){
                return i;
            }
            i++;
        }
        return -1;
    }
}