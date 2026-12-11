class Solution {
    int[] charFreq = new int[26];

    public int characterReplacement(String s, int k) {
        int longest = 0;
        int left = 0;
        for (int right = 0; right < s.length(); right++) {
            char c = s.charAt(right);
            charFreq[c - 'A']++;

            int substringLength = right - left + 1;
            while (substringLength - getMostFrequent() > k && left <= right) {
                char leftChar = s.charAt(left);
                charFreq[leftChar - 'A']--;
                left++;
                substringLength = right - left + 1;
            }

            longest = substringLength > longest ? substringLength : longest;
        }

        return longest;
    }

    private int getMostFrequent() {
        int mostFreq = -1;
        for (int i : charFreq) {
            mostFreq = i > mostFreq ? i : mostFreq;
        }
        return mostFreq;
    }
}
