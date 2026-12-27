class Solution {
    public long subArrayRanges(int[] nums) {
        long total = 0;
        for(int i = 0; i < nums.length; i++) {
            int min = nums[i];
            int max = nums[i];
            for(int j = i; j < nums.length; j++) {
                if(min > nums[j]) min = nums[j];
                if(max < nums[j]) max = nums[j];
                total += (long) max - min;
            }
        }
        return total;
    }
}