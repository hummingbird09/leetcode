class Solution {
    public String makeGood(String s) {
        char[] arr = s.toCharArray();
        Stack<Character> st = new Stack<>();
        
        for (int i = 0; i < arr.length; i++) {
           
            if (!st.isEmpty() && Math.abs(st.peek() - arr[i]) == 32) {
                st.pop();
            } else {
                st.push(arr[i]);
            }
        }
        
       
        StringBuilder ans = new StringBuilder();
        while (!st.isEmpty()) {
            ans.append(st.pop());
        }
        
       
        return ans.reverse().toString();
    }
}