class Solution {
    public int calPoints(String[] operations) {
        Stack<Integer> st = new Stack<>();
        for(String str : operations){
            if(str.equals("C"))
                st.pop();
            else if(str.equals("D")){
                st.push(st.peek() * 2);
            }
            else if(str.equals("+")){
                int ele1 = st.pop();
                int ele2 = st.peek();
                int twoSum = ele1 + ele2;
                st.push(ele1);
                st.push(twoSum);
            }
            else{
                st.push(Integer.parseInt(str));
            }
        }
        int total = 0;
        while(!st.isEmpty()){
            total += st.pop();
        }
        return total;

    }
}