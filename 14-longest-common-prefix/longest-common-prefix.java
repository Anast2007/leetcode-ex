class Solution {
    public String longestCommonPrefix(String[] strs) {
        String p = strs[0];
        for(String w : strs){
            while(!w.startsWith(p)) {
                p = p.substring(0, p.length() - 1);
            }
        }
        return p;
    }
}