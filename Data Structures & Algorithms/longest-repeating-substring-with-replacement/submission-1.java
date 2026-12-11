class Solution {
    public int characterReplacement(String s, int k) {
        int[] charFreq = new int[26];
        int longest = 0;
        int left = 0;
        int mostFrequent = 0;

        for (int right = 0; right < s.length(); right++) {
            int index = s.charAt(right) - 'A';
            charFreq[index]++;
            mostFrequent = Math.max(mostFrequent, charFreq[index]);

            int substringLength = right - left + 1;
            while (substringLength - mostFrequent > k && left <= right) {
                char leftChar = s.charAt(left);
                charFreq[leftChar - 'A']--;
                left++;
                substringLength--;
            }

            longest = Math.max(longest, substringLength);
        }

        return longest;
    }
}
