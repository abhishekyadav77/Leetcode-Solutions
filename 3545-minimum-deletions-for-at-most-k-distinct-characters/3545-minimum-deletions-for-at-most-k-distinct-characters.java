class Solution {
    public int minDeletion(String s, int k) {
        int[] freq = new int[26];
        
        // Count the frequency of each lowercase letter
        for (char c : s.toCharArray()) {
            freq[c - 'a']++;
        }
        
        // Sort frequencies in ascending order
        Arrays.sort(freq);
        
        int deletions = 0;
        // Keep the top 'k' most frequent characters (indices 26 - k to 25)
        // Delete all occurrences of the remaining (26 - k) least frequent characters
        for (int i = 0; i < 26 - k; i++) {
            deletions += freq[i];
        }
        
        return deletions;
    }
}