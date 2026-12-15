class Solution {
    public boolean checkInclusion(String s1, String s2) {
        if (s2.length() < s1.length()) {
            return false;
        }

        Map<Character, Integer> map = new HashMap<>();
        for (int i = 0; i < s1.length(); i++) {
            char c = s1.charAt(i);
            map.put(c, map.getOrDefault(c, 0) + 1);
        }

        int right = 0;
        for (int i = 0; i < s1.length(); i++) {
            char c = s2.charAt(i);
            decrementCharFreq(c, map);
            right = i;
        }

        if (checkPositiveFreq(map)) return true;

        int left = 0;
        while (right < s2.length() - 1) {
            right++;
            decrementCharFreq(s2.charAt(right), map);

            char charAtLeftPointer = s2.charAt(left);
            map.put(charAtLeftPointer, map.getOrDefault(charAtLeftPointer, 0) + 1);
            left++;

            if (checkPositiveFreq(map)) return true;
        }

        return false;
    }

    public boolean checkPositiveFreq(Map<Character, Integer> map) {
        for (int value : map.values()) {
            if (value > 0) {
                return false;
            }
        }
        return true;
    }

    private void decrementCharFreq(char c, Map<Character, Integer> map) {
        if (map.containsKey(c)) {
            map.put(c, map.get(c) - 1);
            if (map.get(c) == 0) {
                map.remove(c);
            }
        } else {
            map.put(c, -1);
        }
    }
}

/*


l: -1
e: -1

*/
