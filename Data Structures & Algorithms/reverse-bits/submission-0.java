class Solution {
    public int reverseBits(int n) {
        String s = Integer.toBinaryString(n);
        StringBuilder sb = new StringBuilder();

        for (int i = s.length() - 1; i >= 0; i--) {
            sb.append(s.charAt(i));
        }
        for (int i = s.length(); i < 32; i++) {
            sb.append("0");
        }

        return Integer.parseUnsignedInt(sb.toString(), 2);
    }
}


/*
111

1
10

*/