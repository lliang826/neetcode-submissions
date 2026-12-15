class Solution {
    public boolean isAnagram(String s, String t) {
        if (s.length() != t.length()) {
            return false;
        }

        int[] freq = new int[26];
        int zeroes = 26;

        for (int i = 0; i < s.length(); i++) {
            int index = s.charAt(i) - 'a';
            if (freq[index] == 0) {
                zeroes--;
            }
            freq[index]++;
        }

        for (int i = 0; i < t.length(); i++) {
            int index = t.charAt(i) - 'a';
            freq[index]--;
            if (freq[index] == 0) {
                zeroes++;
            }
        }

        return zeroes == 26;
    }
}
