class Solution {
    public int minFlips(int a, int b, int c) {
        int count = 0;
        while (a > 0 || b > 0 || c > 0) {
            int x = a % 2, y = b % 2, z = c % 2;
            if (z == 1) {
                if (x == 0 && y == 0) {
                    count++;
                }
            } else {
                count += x + y;
            }
            a /= 2;
            b /= 2;
            c /= 2;
        }
        return count;
    }
}