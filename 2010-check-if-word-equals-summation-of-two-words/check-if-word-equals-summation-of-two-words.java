class Solution {
    public boolean isSumEqual(String firstWord, String secondWord, String targetWord) {
        int a = convert(firstWord);
        int b = convert(secondWord);
        int c = convert(targetWord);
        return a + b == c;
    }
    public int convert(String s) {
        int num = 0;
        for (char ch : s.toCharArray()) {
            num = num * 10 + (ch - 'a');
        }
        return num;
    }
}