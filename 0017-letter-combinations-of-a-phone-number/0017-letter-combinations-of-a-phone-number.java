import java.util.*;

class Solution {
    public List<String> letterCombinations(String digits) {
        List<String> result = new ArrayList<>();
        if (digits == null || digits.isEmpty()) {
            return result;
        }

        // 1. Map each character digit to a List of Characters
        Map<Character, List<Character>> m = new HashMap<>();
        m.put('2', List.of('a', 'b', 'c'));
        m.put('3', List.of('d', 'e', 'f'));
        m.put('4', List.of('g', 'h', 'i'));
        m.put('5', List.of('j', 'k', 'l'));
        m.put('6', List.of('m', 'n', 'o'));
        m.put('7', List.of('p', 'q', 'r', 's'));
        m.put('8', List.of('t', 'u', 'v'));
        m.put('9', List.of('w', 'x', 'y', 'z'));

        // Seed result with an empty string to start building combinations
        result.add("");

        // 2. Use 'for' instead of 'while' to iterate over each digit
        for (char c : digits.toCharArray()) {
            List<Character> r = m.get(c);
            List<String> temp = new ArrayList<>();

            // 3. Combine every existing string with every letter of the current digit
            for (String existing : result) {
                for (int i = 0; i < r.size(); i++) {
                    temp.add(existing + r.get(i));
                }
            }
            
            // Update result with the newly formed combinations
            result = temp;
        }

        return result;
    }
}
