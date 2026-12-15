class Solution {
    int zeroes = 26;
    int[] arr = new int[26];

    public boolean checkInclusion(String s1, String s2) {
        for (int i = 0; i < s1.length(); i++) {
            updateZeroes(s1.charAt(i) - 'a', 1);
        }

        int left = 0;
        for (int right = 0; right < s2.length(); right++) {
            updateZeroes(s2.charAt(right) - 'a', -1);

            if (right - left + 1 > s1.length()) {
                updateZeroes(s2.charAt(left) - 'a', 1);
                left++;
            }

            if (zeroes == 26) {
                return true;
            }
        }
        return false;
    }

    public void updateZeroes(int index, int delta) {
        if (arr[index] == 0) {
            zeroes--;
        }
        arr[index] += delta;
        if (arr[index] == 0) {
            zeroes++;
        }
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