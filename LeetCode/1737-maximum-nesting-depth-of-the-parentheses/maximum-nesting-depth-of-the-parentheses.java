class Solution {
    public int maxDepth(String s) {
           Stack<Character> stack = new Stack<>();
           int depth = 0;
           for(int i=0;i<s.length();i++){
            char ch = s.charAt(i);
            if(ch == '(')
                stack.push(ch);
            if(ch == ')')
                stack.pop();
            depth = Math.max(stack.size(),depth);
           }
           return depth;
    }
}