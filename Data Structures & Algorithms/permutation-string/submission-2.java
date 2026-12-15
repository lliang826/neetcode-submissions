class Solution {
    public boolean checkInclusion(String s1, String s2) {
        int[] arr = new int[26];
        for (int i = 0; i < s1.length(); i++) {
            char c = s1.charAt(i);
            arr[c - 'a']++;
        }

        int left = 0;
        for (int right = 0; right < s2.length(); right++) {
            arr[s2.charAt(right) - 'a']--;

            if (right - left + 1 > s1.length()) {
                arr[s2.charAt(left) - 'a']++;
                left++;
            }

            if (checkPositiveFreq(arr)) {
                return true;
            }
        }
        return false;
    }

    private boolean checkPositiveFreq(int[] arr) {
        for (int i : arr) {
            if (i != 0) {
                return false;
            }
        }
        return true;
    }
}


/*

a: 1
b: 1
c: 1
l: -1
e: -1


h: 1
e: 0
l: -1
o: -5


*/