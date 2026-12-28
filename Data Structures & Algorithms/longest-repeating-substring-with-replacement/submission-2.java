class Solution {
    public int characterReplacement(String s, int k) {
        int[] arr = new int[26];
        int maxLength = 0;

        int left = 0;
        for (int right = 0; right < s.length(); right++) {
            int indexRight = s.charAt(right) - 'A';
            arr[indexRight]++;

            while (!isValid(arr, k)) {
                int indexLeft = s.charAt(left) - 'A';
                arr[indexLeft]--;
                left++;
            }
            maxLength = Math.max(maxLength, right - left + 1);
        }

        return maxLength;
    }

    private boolean isValid(int[] arr, int k) {
        int total = 0;
        int mostFreqLength = 0;

        for (int i = 0; i < arr.length; i++) {
            mostFreqLength = Math.max(mostFreqLength, arr[i]);
            total += arr[i];
        }
        return total - mostFreqLength <= k;
    }
}
