class Solution {
    public String longestCommonPrefix(String[] strs) {
        Arrays.sort(strs);
        int n = strs.length;
        String first = strs[0];
        String last = strs[n-1];
        int limit = Math.min(first.length(),last.length());
        int i=0;
        while(i<limit && first.charAt(i) == last.charAt(i))
            i++;
        return first.substring(0,i);
    }
}