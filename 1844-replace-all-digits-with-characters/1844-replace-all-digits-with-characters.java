class Solution {
    public String replaceDigits(String s) {
        char[] c = s.toCharArray();
        for(int i = 1; i<c.length ; i++){
            if(i%2 != 0){
                c[i] = shift(c[i-1],c[i]-'0');
            }
        }
        return String.valueOf(c);


        
    }
    public char shift(char c , int  n){
        char ans = (char)(c+n);
        return ans;
    }
}