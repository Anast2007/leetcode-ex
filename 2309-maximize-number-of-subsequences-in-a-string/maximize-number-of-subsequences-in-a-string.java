class Solution {
    public long maximumSubsequenceCount(String text, String pattern) {
        char a = pattern.charAt(0);
        char b = pattern.charAt(1);
        long countA = 0;
        long countB = 0;
        long ans = 0;
        for (char c : text.toCharArray()) {
            if (c == b) {
                ans += countA;
                countB++;
            }
            if (c == a) countA++;
        }
        return ans + Math.max(countA, countB);
    }
}