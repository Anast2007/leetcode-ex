class Solution {
    public int findClosestNumber(int[] nums) {
        int n = nums[0];
        for(int x : nums) {
            int a = Math.abs(x);
            int b = Math.abs(n);
            if(a < b || (a == b && x > n)) n = x;
        }
        return n;
    }
}