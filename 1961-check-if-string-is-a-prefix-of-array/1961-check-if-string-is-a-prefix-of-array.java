class Solution {
    public boolean isPrefixString(String s, String[] words) {
        StringBuilder sb = new StringBuilder();
        
        for (String word : words) {
            sb.append(word);
            
            // If lengths match, check if the built string equals s
            if (sb.length() == s.length()) {
                return sb.toString().equals(s);
            }
            
            // If it exceeds s.length(), s cannot be formed by a prefix of words
            if (sb.length() > s.length()) {
                return false;
            }
        }
        
        return false;
    }
}