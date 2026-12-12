class Solution {
    public long maxProduct(int[] nums) {
        Arrays.sort(nums);
        int n = nums.length;
        long a = nums[0], b = nums[1], c = nums[n - 2], d = nums[n - 1];
        final long M = 100_000L;
        long c1 = a * b * M;
        long c2 = c * d * M;
        long c3 = a * d * (-M);
        return Math.max(c1, Math.max(c2, c3));
    }
}