class Solution {
    public String reverseWords(String s) {
        String[] str = s.trim().split("\\s+");
        StringBuilder sb = new StringBuilder();
        for (int i=str.length - 1;i>=0;i--){
            sb.append(str[i]);
            if(i!=0)
                sb.append(" ");
        }
        return sb.toString();
        // String[] words = s.trim().split("\\s+");
        // StringBuilder res = new StringBuilder();
        // for(int i=words.length - 1;i>=0;i--){
        //     res.append(words[i]);
        //     if(i!=0){
        //         res.append(" ");
        //     }
        // }
        // return res.toString();
        // String[] words = s.trim().split("\\s+");
        // // StringBuilder result = new StringBuilder();
        // String res = "";
        // for(int i=words.length - 1;i>0;i--){
        //    res += words[i] + " ";  
        // }
        // return res + words[0];
    }
}