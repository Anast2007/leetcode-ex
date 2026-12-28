class Solution {
    public boolean checkZeroOnes(String s) {
        int ones = 0, zeros = 0;
        int maxOnes = 0, maxZeros = 0;
        for (char ch : s.toCharArray()) {
            if (ch == '1') {
                ones++;
                zeros = 0;
            } else {
                zeros++;
                ones = 0;
            }

            maxOnes = Math.max(maxOnes, ones);
            maxZeros = Math.max(maxZeros, zeros);
        }
        return maxOnes > maxZeros;
    }
}