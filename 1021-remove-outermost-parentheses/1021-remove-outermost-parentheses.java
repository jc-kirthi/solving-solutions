class Solution {
    public String removeOuterParentheses(String s) {
        Stack<Character> st = new Stack<>();
        StringBuilder sb = new StringBuilder();
        int i = 0;
        
        while (i < s.length()) {
            char c = s.charAt(i);
            
            if (c == '(') {
                if (!st.empty()) {
                    sb.append(c);
                }
                st.push(c);
            } else {
                st.pop();
                if (!st.empty()) {
                    sb.append(c);
                }
            }
            
            i++;
        }
        
        return sb.toString();
    }
}
