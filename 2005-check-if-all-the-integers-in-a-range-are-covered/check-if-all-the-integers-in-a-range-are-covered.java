class Solution {
    public boolean isCovered(int[][] ranges, int left, int right) {
        int c=0;
        for(int i=left;i<=right;i++){
            for(int a[]:ranges){
                if((i>=a[0] && i<=a[1])) {
                    c++;
                    break;
                }
            }
        }
        return c==right-left+1;
    }
}