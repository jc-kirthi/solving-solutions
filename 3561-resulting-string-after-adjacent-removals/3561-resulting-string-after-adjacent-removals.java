class Solution {
    public String resultingString(String s) {
        Stack<Character> st = new Stack<>();
        int i = 0;
        
        while (i < s.length()) {
            int b = s.charAt(i) - '0';
            
            if (!st.empty() && (Math.abs((st.peek() - '0') - b) == 1 || Math.abs((st.peek() - '0') - b) == 25)) 
                st.pop();
            else 
                st.push(s.charAt(i));
            
            i++;
        }
        
        StringBuilder sb = new StringBuilder();
        for (char ch : st) 
            sb.append(ch);
        
        return sb.toString();
    }
}
