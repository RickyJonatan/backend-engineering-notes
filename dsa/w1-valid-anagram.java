// Pattern: Fixed-Size Frequency Array (ASCII Lowercase)
// Complexity: Time O(n), Space O(1)
// Key Takeaway: Single-pass increment/decrement avoids sorting overhead; use Map<Integer, Integer> with codePoints() if Unicode support is required.
class Solution {
    public boolean isAnagram(String s, String t) {
        if (s.length() != t.length()) return false;

        int[] charCounts = new int[26];
        for (int i = 0; i < s.length(); i++) {
            charCounts[s.charAt(i) - 'a']++;
            charCounts[t.charAt(i) - 'a']--;
        }

        for (int count : charCounts) {
            if (count != 0) return false;
        }
        return true;
    }
}
