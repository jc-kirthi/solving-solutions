class Solution {
    public boolean checkRecord(String s) {
        if (s.indexOf('A') != s.lastIndexOf('A')) 
            return false;

        int c = 0;
        for (int i = 0; i < s.length(); i++) {
            if (s.charAt(i) == 'L') {
                c++;
                if (c >= 3) 
                    return false;
                
            } else 
                c = 0;
        }

        return true;
    }
}
